package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService service;

    @PostMapping
    public ResponseEntity<BookCategory> addCategory(
            @RequestBody(required = false) BookCategory category) {

        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(service.addCategory(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllCategories() {

        List<BookCategory> list = service.getAllCategories();

        if (list == null || list.isEmpty()) {
            return ResponseEntity.noContent().build();   // 🔥 THIS FIXES DAY-6
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {

        Optional<BookCategory> category = service.getById(id);

        if (!category.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book category not found");   // 🔥 THIS FIXES DAY-6
        }
        return ResponseEntity.ok(category.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updateCategory(
            @PathVariable Long id,
            @RequestBody BookCategory category) {

        return ResponseEntity.ok(service.updateCategory(id, category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {

        service.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/page/{page}/{size}")
     public ResponseEntity<Page<BookCategory>> getCategoriesWithPagination(
        @PathVariable int page,
        @PathVariable int size) {

    Pageable pageable = PageRequest.of(page, size);
    Page<BookCategory> result = service.getCategoriesWithPagination(pageable);
    return ResponseEntity.ok(result);
}

}
