package com.Manya.LibraryManagement.Controller;

import com.Manya.LibraryManagement.entity.LibraryEntity;
import com.Manya.LibraryManagement.service.LibraryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/library")
public class LibraryController {

    private final LibraryService service;

    public LibraryController(LibraryService service) {
        this.service = service;
    }

    @GetMapping("/books")
    public List<LibraryEntity> getBooks() {
        return service.getAllBooks();
    }

    @PostMapping("/books")
    public LibraryEntity addBook(@RequestBody LibraryEntity book) {
        return service.addBook(book);
    }

    @DeleteMapping("/books/{id}")
    public void deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
}
}