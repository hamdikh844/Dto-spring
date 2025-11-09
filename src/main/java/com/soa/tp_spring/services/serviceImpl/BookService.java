package com.soa.tp_spring.services.serviceImpl;

import com.soa.tp_spring.config.LibraryMapper;
import com.soa.tp_spring.dao.entities.Book;
import com.soa.tp_spring.dao.entities.Library;
import com.soa.tp_spring.dao.repositories.BookRepository;
import com.soa.tp_spring.dao.repositories.LibraryRepository;
import com.soa.tp_spring.dto.BookDTO;
import com.soa.tp_spring.services.IService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService implements IService<BookDTO, Integer> {

    private final BookRepository bookRepository;
    private final LibraryRepository libraryRepository;
    private final LibraryMapper libraryMapperl;

    public BookService(BookRepository bookRepository, LibraryRepository libraryRepository, LibraryMapper libraryMapperl) {
        this.bookRepository = bookRepository;

        this.libraryRepository = libraryRepository;
        this.libraryMapperl = libraryMapperl;
    }

    @Override
    public BookDTO getOne(Integer id) {

        Optional<Book> book = bookRepository.findById(id);
        if (book.isPresent()) {
            return libraryMapperl.toBookDTO(book.get());
        } else {
            throw new EntityNotFoundException("Book not found with id: " + id);
        }
    }

    @Override
    public List<BookDTO> getAll() {

        List<Book> books = bookRepository.findAll();
        List<BookDTO> bookDTOs = new ArrayList<>();
        for (Book book : books) {
            bookDTOs.add(libraryMapperl.toBookDTO(book));
        }
        return bookDTOs;

    }

    @Override
    public void save(BookDTO bookDTO) throws EntityNotFoundException {
        if (bookDTO.libraryDTO() == null || bookDTO.libraryDTO().id() == null) {
            throw new EntityNotFoundException("Valid library ID is required.");
        }

        Library library = libraryRepository.findById(bookDTO.libraryDTO().id())
                .orElseThrow(() -> new EntityNotFoundException("Library not found with id: " + bookDTO.libraryDTO().id()));

        Book book = libraryMapperl.toBook(bookDTO);
        book.setLibrary(library);
        bookRepository.save(book);
    }
    @Override
    public void delete(Integer id) {
        bookRepository.deleteById(id);

    }
    @Override
    public void update(BookDTO bookDTO, Integer id) {
        Optional<Book> existingBookOpt = bookRepository.findById(id);
        if (!existingBookOpt.isPresent()) {
            throw new EntityNotFoundException("Book not found for update with id: " + id);
        }

        Book updatedBook = libraryMapperl.toBook(bookDTO);
        updatedBook.setId(id);
        bookRepository.save(updatedBook);
    }




}
