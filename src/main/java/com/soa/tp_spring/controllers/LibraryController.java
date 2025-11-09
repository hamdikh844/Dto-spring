package com.soa.tp_spring.controllers;

import com.soa.tp_spring.dto.LibraryDTO;
import com.soa.tp_spring.services.serviceImpl.LibraryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libraries")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public ResponseEntity<List<LibraryDTO>> getAllLibraries() {
        return ResponseEntity.ok(libraryService.getAll());
    }

    @GetMapping("/getOne/{id}")
    public ResponseEntity<LibraryDTO> getLibraryById(@PathVariable Integer id) {
        return ResponseEntity.ok(libraryService.getOne(id));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/add")
    public void addLibrary(@RequestBody LibraryDTO libraryDTO) {
        libraryService.save(libraryDTO);
    }

    @ResponseStatus(HttpStatus.ACCEPTED)
    @PutMapping("/update/{id}")
    public void updateLibrary(@RequestBody LibraryDTO libraryDTO, @PathVariable Integer id) {
        libraryService.update(libraryDTO, id);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/delete/{id}")
    public void deleteLibrary(Integer id) {
        libraryService.delete(id);
    }

}
