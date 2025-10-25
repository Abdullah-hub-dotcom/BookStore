package com.abdullah.BookStore.Repository;

import com.abdullah.BookStore.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepo extends JpaRepository<Book, Long> {
    List<Book> findByCategory(String category);
    List<Book> findByAuthor_Auth(String auth);
    List<Book> findByTitleContainingIgnoreCase(String title);
}
