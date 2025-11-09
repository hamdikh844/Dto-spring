package com.soa.tp_spring.services.serviceImpl;

import com.soa.tp_spring.config.LibraryMapper;
import com.soa.tp_spring.dao.entities.Book;
import com.soa.tp_spring.dao.entities.Library;
import com.soa.tp_spring.dao.repositories.LibraryRepository;
import com.soa.tp_spring.dto.LibraryDTO;
import com.soa.tp_spring.services.IService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryService implements IService<LibraryDTO, Integer> {

    private final LibraryRepository libraryRepository;

    private final LibraryMapper libraryMapper;

    public LibraryService(LibraryRepository libraryRepository, LibraryMapper libraryMapper) {
        this.libraryRepository = libraryRepository;
        this.libraryMapper = libraryMapper;
    }

    @Override
    public LibraryDTO getOne(Integer id) throws EntityNotFoundException {
        //TODO get a library entity based on @param id and map it to its DTO
        // then return it if it exists or throw an exception otherwise
        Optional<Library> library = libraryRepository.findById(id);
        if (library.isPresent()){
            LibraryDTO dto = libraryMapper.toLibraryDTO(library.get());
            return dto;
        }else {
            throw new EntityNotFoundException("library not found");
        }


    }

    @Override
    public List<LibraryDTO> getAll() {
        List<Library> libraries = libraryRepository.findAll();
        List<LibraryDTO> dtos = new ArrayList<>();
        for (Library library : libraries) {
            dtos.add(libraryMapper.toLibraryDTO(library));
        }
        return dtos;
    }



        //TODO implement the getAll() method
        // and map the entities to the DTOs before returning the result



    @Override
    public void save(LibraryDTO libraryDTO) {
        Library library = libraryMapper.toLibrary(libraryDTO);
        libraryRepository.save(library);
        //TODO map the @param libraryDTO to the entity and save it
    }

    @Override
    public void delete(Integer id) {
//        Optional<Library>library=libraryRepository.findById(id);
//        if(library.isPresent()){
//
//
//        }
//        else {
//            throw new EntityNotFoundException("library not found ");
//        }
        libraryRepository.deleteById(id);
    }

    @Override
    public void update(LibraryDTO libraryDTO, Integer id) {
        Optional<Library> optionallibrary=libraryRepository.findById(id);
        if(optionallibrary.isPresent()){
            Library library1=optionallibrary.get();
            Library updatedLibrary = libraryMapper.toLibrary(libraryDTO);
            updatedLibrary.setId(id);
            libraryRepository.save(updatedLibrary);


        }
        //TODO : find the library that corresponds to @param id and map
        // @param libraryDTO to it, finally update the existing book

    }
}
