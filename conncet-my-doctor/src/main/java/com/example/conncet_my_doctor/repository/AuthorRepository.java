package com.example.conncet_my_doctor.repository;

import com.example.conncet_my_doctor.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Integer> {
    Optional<Author> findByEmail(String email);
    List<Author> findByAuthorNameContainingIgnoreCase(String authorName);
}
