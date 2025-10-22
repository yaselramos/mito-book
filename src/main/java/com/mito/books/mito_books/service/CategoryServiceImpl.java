package com.mito.books.mito_books.service;

import com.mito.books.mito_books.model.Book;
import com.mito.books.mito_books.model.Category;
import com.mito.books.mito_books.repository.BookRepository;
import com.mito.books.mito_books.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public Category saveCategory(Category book) {
        return categoryRepository.save(book);
    }

    @Override
    public Category updateCategory(Integer id,Category book) {
        book.setIdCategory(id);
        return  categoryRepository.save(book);
    }

    @Override
    public Category getCategoryById(Integer id) {
        return  categoryRepository.findById(id).orElse(new Category(0,"f"));
    }

    @Override
    public List<Category> getAllCategory() {
        return  categoryRepository.findAll();
    }

    @Override
    public void deleteCategory(Integer id) {
        categoryRepository.deleteById(id);
    }
}
