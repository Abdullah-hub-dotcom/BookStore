package com.abdullah.BookStore.Service;

import com.abdullah.BookStore.Model.Author;
import com.abdullah.BookStore.Model.Book;
import com.abdullah.BookStore.Repository.AuthorRepo;
import com.abdullah.BookStore.Repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private AuthorRepo authorRepo;

    public List<Book> getallbooks() {
        return bookRepo.findAll();
    }

    public Optional<Book> getbookbyid(Long id) {
        return bookRepo.findById(id);
    }

    public Book addbooks(Book book) {
        // ✅ FIXED: Allow auto ID
        if (book.getAuthor() != null && book.getAuthor().getId() != null) {
            Author author = authorRepo.findById(book.getAuthor().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid author ID"));
            book.setAuthor(author);
        }
        return bookRepo.save(book);
    }

    public Book updatebook(Long id, Book book) {
        return bookRepo.findById(id)
                .map(existing -> {
                    existing.setTitle(book.getTitle());
                    existing.setIsbn(book.getIsbn());
                    existing.setCategory(book.getCategory());
                    existing.setPrice(book.getPrice());
                    existing.setPublishdate(book.getPublishdate());
                    if (book.getAuthor() != null && book.getAuthor().getId() != null) {
                        Author author = authorRepo.findById(book.getAuthor().getId())
                                .orElseThrow(() -> new IllegalArgumentException("Invalid author ID"));
                        existing.setAuthor(author);
                    }
                    return bookRepo.save(existing);
                }).orElseThrow(() -> new IllegalArgumentException("Book not found"));
    }

    public void deletebyid(Long id) {
        bookRepo.deleteById(id);
    }

    public List<Book> findByTitleContainingIgnoreCase(String title) {
        return bookRepo.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> findByCategory(String category) {
        return bookRepo.findByCategory(category);
    }
}
