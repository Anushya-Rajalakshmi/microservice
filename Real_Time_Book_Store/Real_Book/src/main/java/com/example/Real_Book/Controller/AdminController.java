package com.example.Real_Book.Controller;


import com.example.Real_Book.model.Book;
import com.example.Real_Book.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    AdminService adminService;

    @GetMapping("/all")
    public List<Book> getAllBooks(){
       return adminService.getAllBooks();
    }

    @GetMapping("/{bookid}")
    public Optional<Book> getBookById(@PathVariable("bookid") int bookid){
        return adminService.getBookById(bookid);
    }

    @PostMapping("/add")
    public String createBook(@RequestBody Book book){
        adminService.createBook(book);
        return "Book added";
    }

    @PutMapping("/update/{bookid}")
    public String updateBook(@PathVariable("bookid") int bookid,@RequestBody Book book){
        adminService.updatebook(bookid,book);
        return "Book updated";
    }

    @DeleteMapping("/delete/{bookid}")
    public String deleteBook(@PathVariable("bookid") int bookid){
        adminService.deleteBookById(bookid);
        return "Book deleted";
    }
}
