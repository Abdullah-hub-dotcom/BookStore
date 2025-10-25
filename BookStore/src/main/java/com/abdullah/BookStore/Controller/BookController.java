package com.abdullah.BookStore.Controller;

import com.abdullah.BookStore.Model.Book;
import com.abdullah.BookStore.Service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getbook() {
        return bookService.getallbooks();
    }

    @GetMapping("/getbook/{id}")
    public Optional<Book> getbookbyid(@PathVariable Long id) {
        return bookService.getbookbyid(id);
    }

    @PostMapping
    public Book createbooks(@Valid @RequestBody Book book) {
        return bookService.addbooks(book);
    }

    @PutMapping("/updatebook/{id}")
    public Book updatebook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.updatebook(id, book);
    }

    @DeleteMapping("/{id}")
    public void deletebyid(@PathVariable Long id) {
        bookService.deletebyid(id);
    }

    // ✅ FIXED: Removed extra /books in path
    @GetMapping("/byCategory/{category}")
    public List<Book> getBooksByCategory(@PathVariable String category) {
        return bookService.findByCategory(category);
    }

    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String title) {
        return bookService.findByTitleContainingIgnoreCase(title);
    }
}
