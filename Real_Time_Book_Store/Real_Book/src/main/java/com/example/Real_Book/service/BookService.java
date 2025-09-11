package com.example.Real_Book.service;

import com.example.Real_Book.dao.BookRepo;
import com.example.Real_Book.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    BookRepo bookRepo;

    public List<Book> getAllBook() {return bookRepo.findAll();}

    public Optional<Book> getBookById(int bookid) {return bookRepo.findById(bookid);}

    public List<Book> getBookByAuthor(String author) {
        return bookRepo.findByAuthor(author);
    }

    public List<Book> getBookByLanguage(String language) {
        return bookRepo.findByLanguage(language);
    }

    public List<Book> getBookByGenre(String genre) {
        return bookRepo.findByGenre(genre);
    }

    public List<Book> getBookByDate() {
        LocalDate today = LocalDate.now();
        LocalDate beforeThree = today.minusDays(3);

        return bookRepo.findByDateBetween(beforeThree, today);
    }

    public List<Book> getByAwards() {
        return bookRepo.findByAwardsIsNotNull();
    }

    //------------------------------------------------


    public List<Book> getAllBooksSortedByPrice() {
        return bookRepo.findAllBooksSortedByPrice();
    }

    public List<Book> getBooksArrivedNewSortedByPrice() {
        LocalDate today = LocalDate.now();
        LocalDate beforeThree = today.minusDays(3);

        return bookRepo.findByNewArrivalSorted(beforeThree, today);
    }

    public List<Book> getSortedBookByAuthor(String author) {
        return bookRepo.getBookSortedByAuthor(author);
    }

    public List<Book> getBooksLanguageSortedByPrice(String language) {
        return bookRepo.getBooksByLanguageSorted(language);
    }

    public List<Book> getBooksGenreSortedByPrice(String genre) {
        return bookRepo.getBookByGenreSorted(genre);
    }

}
