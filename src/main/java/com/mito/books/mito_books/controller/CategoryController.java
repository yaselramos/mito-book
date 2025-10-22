package com.mito.books.mito_books.controller;


import com.mito.books.mito_books.model.Category;
import com.mito.books.mito_books.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/categorys")
public class CategoryController {

    @Autowired
    CategoryService service;

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategorys(){
        List<Category> list = service.getAllCategory();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategory(@PathVariable("id") Integer id){
        Category Category = service.getCategoryById(id);

        return ResponseEntity.ok(Category);
    }

    @PostMapping
    public ResponseEntity<Category> saveCategory(@RequestBody Category Category){
        Category newCategory = service.saveCategory(Category);

        return ResponseEntity.status(HttpStatus.CREATED).body(newCategory);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Integer id, @RequestBody Category Category){
        Category newCategory = service.updateCategory(id, Category);

        return ResponseEntity.ok(newCategory);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("id") Integer id){
        service.deleteCategory(id);

        return ResponseEntity.noContent().build();
    }

}
