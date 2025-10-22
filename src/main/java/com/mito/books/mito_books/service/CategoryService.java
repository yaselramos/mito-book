package com.mito.books.mito_books.service;


import com.mito.books.mito_books.model.Category;

import java.util.List;

public interface CategoryService {
   Category saveCategory(Category category);
   Category updateCategory(Integer id,Category category);
   Category getCategoryById(Integer id);
   List<Category> getAllCategory();
   void deleteCategory(Integer id);
}
