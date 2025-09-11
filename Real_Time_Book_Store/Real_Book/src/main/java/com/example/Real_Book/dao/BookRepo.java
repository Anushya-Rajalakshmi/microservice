package com.example.Real_Book.dao;

import com.example.Real_Book.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookRepo extends JpaRepository<Book,Integer> {
    List<Book> findByAuthor(String author);

    List<Book> findByLanguage(String language);

    List<Book> findByGenre(String genre);

    @Query("SELECT b FROM Book b WHERE b.awards IS NOT NULL")
    List<Book> findByAwardsIsNotNull();

    List<Book> findByDateBetween(LocalDate beforeThree, LocalDate today);

    @Query(value = "SELECT * FROM Book ORDER BY price ASC", nativeQuery = true)
    List<Book> findAllBooksSortedByPrice();

    @Query(value = "SELECT * FROM Book " +
            "WHERE date BETWEEN :beforeThree AND :today " +
            "ORDER BY price ASC", nativeQuery = true)
    List<Book> findByNewArrivalSorted(@Param("beforeThree")LocalDate beforeThree,@Param("today")LocalDate today);

    @Query(value = "SELECT * FROM Book WHERE author = :author ORDER BY price ASC", nativeQuery = true)
    List<Book> getBookSortedByAuthor(@Param("author") String author);

    @Query(value = "SELECT * FROM Book WHERE language = :language ORDER BY price ASC", nativeQuery = true)
    List<Book> getBooksByLanguageSorted(@Param("language") String language);

    @Query(value = "SELECT * FROM Book WHERE genre = :genre ORDER BY price ASC", nativeQuery = true)
    List<Book> getBookByGenreSorted(@Param("genre") String genre);


}
