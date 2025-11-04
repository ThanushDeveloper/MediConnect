package com.example.conncet_my_doctor.service.impl;

import com.example.conncet_my_doctor.model.Author;
import com.example.conncet_my_doctor.repository.AuthorRepository;
import com.example.conncet_my_doctor.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public List<Author> getAllAuthors() { return authorRepository.findAll(); }

    public Author getAuthorById(Integer id) { return authorRepository.findById(id).orElse(null); }

    public Author createAuthor(Author author) { return authorRepository.save(author); }

    public Author updateAuthor(Integer id, Author author) {
        author.setAuthorId(id);
        return authorRepository.save(author);
    }

    public void deleteAuthor(Integer id) { authorRepository.deleteById(id); }

    public Author login(String email, String password) {
        Author author = authorRepository.findByEmail(email).orElse(null);
        if (author != null && author.getPassword().equals(password)) return author;
        return null;
    }

    public Author getByEmail(String email) { return authorRepository.findByEmail(email).orElse(null); }

    public List<Author> searchByName(String name) { return authorRepository.findByAuthorNameContainingIgnoreCase(name); }

    public Long countAuthors() { return authorRepository.count(); }

    public List<Author> getRecentAuthors() { return authorRepository.findAll().stream().limit(10).toList(); }
}
