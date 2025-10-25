package com.abdullah.BookStore.Controller;

import com.abdullah.BookStore.Model.Author;
import com.abdullah.BookStore.Service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping
    public List<Author> getallauthors() {
        return authorService.getallauthors();
    }

    @GetMapping("/{id}")
    public Optional<Author> getauthorbyid(@PathVariable Long id) {
        return authorService.getauthorbyid(id);
    }

    @PostMapping
    public Author createauthor(@RequestBody Author author) {
        return authorService.addauthor(author);
    }

    @PutMapping("/{id}")
    public Author updateauthor(@PathVariable Long id, @RequestBody Author author) {
        return authorService.updateauthor(id, author);
    }

    @DeleteMapping("/{id}")
    public void deleteauthor(@PathVariable Long id) {
        authorService.deleteauthor(id);
    }
}
