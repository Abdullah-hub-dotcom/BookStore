package com.abdullah.BookStore.Service;

import com.abdullah.BookStore.Model.Author;
import com.abdullah.BookStore.Repository.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepo authorRepo;

    public List<Author> getallauthors() {
        return authorRepo.findAll();
    }

    public Optional<Author> getauthorbyid(Long id) {
        return authorRepo.findById(id);
    }

    public Author addauthor(Author author) {
        return authorRepo.save(author);  // ✅ Auto ID
    }

    public Author updateauthor(Long id, Author newAuthor) {
        return authorRepo.findById(id)
                .map(existing -> {
                    existing.setAuth(newAuthor.getAuth());
                    existing.setBio(newAuthor.getBio());
                    return authorRepo.save(existing);
                }).orElseThrow(() -> new IllegalArgumentException("Author not found"));
    }

    public void deleteauthor(Long id) {
        authorRepo.deleteById(id);
    }
}
