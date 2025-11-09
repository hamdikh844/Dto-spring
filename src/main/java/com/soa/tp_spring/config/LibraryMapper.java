package com.soa.tp_spring.config;

import com.soa.tp_spring.dao.entities.Book;
import com.soa.tp_spring.dao.entities.Library;
import com.soa.tp_spring.dto.BookDTO;
import com.soa.tp_spring.dto.LibraryDTO;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueMappingStrategy;

@Mapper(componentModel = "spring", nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
public interface LibraryMapper {
    //TODO complete the mapper interface with the needed methods
    LibraryDTO toLibraryDTO(Library library);
    Library toLibrary(LibraryDTO libraryDTO);
    BookDTO toBookDTO(Book book);
    Book toBook(BookDTO bookDTO);
}
