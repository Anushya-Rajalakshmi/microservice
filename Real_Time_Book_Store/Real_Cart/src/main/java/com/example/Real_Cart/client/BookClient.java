package com.example.Real_Cart.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "Book-client",url = "http://localhost:8092")
public interface BookClient {

    @GetMapping("/book/{bookid}")
    BookResponse getBookById(@PathVariable("bookid") int bookid);


    class BookResponse {
        private int bookid;
        private String bookname;
        private String author;
        private int price;

        public int getBookid() {
            return bookid;
        }

        public void setBookid(int bookid) {
            this.bookid = bookid;
        }

        public String getBookname() {
            return bookname;
        }

        public void setBookname(String bookname) {
            this.bookname = bookname;
        }

        public String getAuthor() {return author;}

        public void setAuthor(String author) {this.author = author;}

        public int getPrice() {return price;}

        public void setPrice(int price) {this.price = price;}
    }
}
