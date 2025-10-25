package com.abdullah.BookStore.Repository;

import com.abdullah.BookStore.Model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepo extends JpaRepository<Author, Long> {}
