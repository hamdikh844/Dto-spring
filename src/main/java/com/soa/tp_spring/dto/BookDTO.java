package com.soa.tp_spring.dto;


import com.fasterxml.jackson.annotation.JsonProperty;

public record BookDTO(
        Integer id,
        String title,
        String author,
        String isbn,
        String publisher,
        Integer pagesNumber,
        //TODO figure out a way to deal with circular dependency in the API calls (eliminate the recursion)
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        LibraryDTO libraryDTO
) {

}
