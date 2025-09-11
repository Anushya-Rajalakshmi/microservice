package com.example.Real_Book.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "Book")
@Data
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookid;
    private String bookname;
    private String author;
    private String language;
    private String genre;
    private int price;
    private LocalDate date;
    private String awards;

//            "bookname": "The Great Adventure",
//            "author": "Anushya",
//            "language": "Tamil",
//            "genre": "Fiction",
//            "price": 349,
//            "date": "2025-09-11",
//            "awards": "Best Seller 2024"

}
