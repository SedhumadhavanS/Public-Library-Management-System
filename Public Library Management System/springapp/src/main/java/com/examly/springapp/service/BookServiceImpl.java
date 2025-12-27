package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepo bookRepo;

    @Override
    public Book addBook(Book book) {
        return bookRepo.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepo.findById(id).orElse(null);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existing = bookRepo.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(book.getTitle());
            existing.setAuthor(book.getAuthor());
            existing.setAvailable(book.getAvailable());
            existing.setBookCategory(book.getBookCategory());
            return bookRepo.save(existing);
        }
        return null;
    }

    @Override
    public List<Book> getBooksByCategoryName(String categoryName) {
        return bookRepo.findByBookCategoryCategoryName(categoryName);
    }

    @Override
    public List<Book> getBooksByTitle(String title) {
        return bookRepo.findByTitle(title);
    }
}
