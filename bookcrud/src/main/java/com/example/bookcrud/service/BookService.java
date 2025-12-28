package com.example.bookcrud.service;

import com.example.bookcrud.entity.Book;
import com.example.bookcrud.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) { this.repo = repo; }

    public Book save(Book book) { return repo.save(book); }

    public List<Book> getAll() { return repo.findAll(); }

    public Book update(Long id, Book book) {
        Book existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        return repo.save(existing);
    }

    public void delete(Long id) {
        if(!repo.existsById(id)) {
            throw new RuntimeException("Book not found with id " + id);
        }
        repo.deleteById(id);
    }
}
