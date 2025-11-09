package com.soa.tp_spring.dto;

import java.util.List;


public record LibraryDTO(
        Integer id,
        String libelle,
        String location,
        List<BookDTO> books) {

}
