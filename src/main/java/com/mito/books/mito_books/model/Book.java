package com.mito.books.mito_books.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int idBook;
    @Column(name = "title", nullable = false, length = 50)
    private String title;
    @Column(name = "autor", nullable = false, length = 20)
    private String author;
    @Column(name = "isbn", nullable = false, length = 10)
    private String isbn;
    private boolean enabled;
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}
