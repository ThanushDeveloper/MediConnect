package com.example.conncet_my_doctor.service;

import com.example.conncet_my_doctor.model.Author;
import java.util.List;

public interface AuthorService {
    List<Author> getAllAuthors();
    Author getAuthorById(Integer id);
    Author createAuthor(Author author);
    Author updateAuthor(Integer id, Author author);
    void deleteAuthor(Integer id);
    Author login(String email, String password);
    Author getByEmail(String email);
    List<Author> searchByName(String name);
    Long countAuthors();
    List<Author> getRecentAuthors();
}
    