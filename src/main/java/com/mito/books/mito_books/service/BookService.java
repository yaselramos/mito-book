package com.mito.books.mito_books.service;

import com.mito.books.mito_books.model.Book;

import java.util.List;

public interface BookService {
   Book saveBook(Book book);
   Book updateBook(Integer id,Book book);
   Book getBookById(Integer id);
   List<Book> getAllBooks();
   void deleteBook(Integer id);
}
