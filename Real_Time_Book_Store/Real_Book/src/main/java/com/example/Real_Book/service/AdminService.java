package com.example.Real_Book.service;

import com.example.Real_Book.dao.BookRepo;
import com.example.Real_Book.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    BookRepo bookRepo;

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public Optional<Book> getBookById(int bookid) {
        return bookRepo.findById(bookid);
    }

    public void createBook(Book book) {
        bookRepo.save(book);
    }

    public void updatebook(int bookid, Book book) {
        Book found= bookRepo.findById(bookid).orElse(null);
        if(found==null){
            System.out.println("book not found");
            return ;
        }

        found.setBookname(book.getBookname());
        found.setAuthor(book.getAuthor());
        found.setLanguage(book.getLanguage());
        found.setGenre(book.getGenre());
        found.setPrice(book.getPrice());
        found.setDate(book.getDate());
        found.setAwards(book.getAwards());

        bookRepo.save(found);
    }

    public void deleteBookById(int bookid) {
        bookRepo.deleteById(bookid);
    }
}
