package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    @Override
    public BookCategory addCategory(BookCategory category) {
        return bookCategoryRepo.save(category);
    }

    @Override
    public List<BookCategory> getAllCategories() {
        return bookCategoryRepo.findAll();
    }

    @Override
    public Optional<BookCategory> getById(Long id) {
        return bookCategoryRepo.findById(id);
    }

    @Override
    public BookCategory updateCategory(Long id, BookCategory category) {
        BookCategory existing = bookCategoryRepo.findById(id).orElse(null);
        existing.setCategoryName(category.getCategoryName());
        return bookCategoryRepo.save(existing);
    }

    @Override
    public void deleteCategory(Long id) {
        bookCategoryRepo.deleteById(id);
    }

    @Override
    public Page<BookCategory> getCategoriesWithPagination(Pageable pageable) {
        return bookCategoryRepo.findAll(pageable);
    }
}
