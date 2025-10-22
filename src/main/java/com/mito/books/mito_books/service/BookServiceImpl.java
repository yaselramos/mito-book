package com.mito.books.mito_books.service;

import com.mito.books.mito_books.model.Book;
import com.mito.books.mito_books.model.Category;
import com.mito.books.mito_books.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService{

    @Autowired
    BookRepository bookRepository;

    @Override
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Integer id,Book book) {
        book.setIdBook(id);
        return  bookRepository.save(book);
    }

    @Override
    public Book getBookById(Integer id) {
        return  bookRepository.findById(id).orElse(new Book(0,"f","f","0.0",true,new Category(0,"f")));
    }

    @Override
    public List<Book> getAllBooks() {
        return  bookRepository.findAll();
    }

    @Override
    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }
}
