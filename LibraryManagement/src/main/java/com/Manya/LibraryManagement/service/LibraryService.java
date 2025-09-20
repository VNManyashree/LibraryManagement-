package com.Manya.LibraryManagement.service;

import com.Manya.LibraryManagement.entity.LibraryEntity;
import com.Manya.LibraryManagement.repository.LibraryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {

    private final LibraryRepository repository;

    public LibraryService(LibraryRepository repository) {
        this.repository = repository;
    }

    public List<LibraryEntity> getAllBooks() {
        return repository.findAll();
    }

    public LibraryEntity addBook(LibraryEntity book) {
        return repository.save(book);
    }

    public void deleteBook(Long id) {
        repository.deleteById(id);
}
}