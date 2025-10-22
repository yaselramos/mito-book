package com.mito.books.mito_books.repository;

import com.mito.books.mito_books.model.Book;
import com.mito.books.mito_books.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

}
