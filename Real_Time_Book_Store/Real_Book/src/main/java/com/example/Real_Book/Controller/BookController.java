package com.example.Real_Book.Controller;


import com.example.Real_Book.model.Book;
import com.example.Real_Book.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    BookService bookService;

    @GetMapping("/all")
    public List<Book> getAllBook(){
        return bookService.getAllBook();
    }

    @GetMapping("/{bookid}")
    public Optional<Book> getBookById(@PathVariable("bookid") int bookid){
        return bookService.getBookById(bookid);
    }

    //Search books by bookname,author,language,awards,genre,newArrival.

    @GetMapping("/author")
    public List<Book> getBookByAuthor(@RequestParam("author") String author){
        return bookService.getBookByAuthor(author);
    }

    @GetMapping("/language")
    public List<Book> getBookByLanguage(@RequestParam("language") String language){
        return bookService.getBookByLanguage(language);
    }

    @GetMapping("/genre")
    public List<Book> getBookByGenre(@RequestParam("genre") String genre){
        return bookService.getBookByGenre(genre);
    }

    @GetMapping("/awards")
    public List<Book> getByAwards(){
        return bookService.getByAwards();
    }

    //new arrival

    @GetMapping("/newArrival")
    public List<Book> getBookByDate(){
        return bookService.getBookByDate();
    }

    //sorting

    @GetMapping("/sort")
    public List<Book> getAllBooksSortedByPrice() {
        return bookService.getAllBooksSortedByPrice();
    }

    @GetMapping("/authorSort")
    public List<Book> getAllBookSortedByAuthor(@Param("author") String author){
        return bookService.getSortedBookByAuthor(author);
    }

    @GetMapping("/newArrivalSort")
    public List<Book> getRecentBooks() {
        return bookService.getBooksArrivedNewSortedByPrice();
    }

    @GetMapping("/languageSort")
    public List<Book> getBooksByLanguageSort(@Param("language") String language) {
        return bookService.getBooksLanguageSortedByPrice(language);
    }

    @GetMapping("/genreSort")
    public List<Book> getBooksByGenreSort(@Param("genre") String genre) {
        return bookService.getBooksGenreSortedByPrice(genre);
    }



}
