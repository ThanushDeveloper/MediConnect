package com.example.conncet_my_doctor.controller;

import com.example.conncet_my_doctor.model.Author;
import com.example.conncet_my_doctor.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
@CrossOrigin("*")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping public ResponseEntity<List<Author>> getAll() { return ResponseEntity.ok(authorService.getAllAuthors()); }
    @GetMapping("/{id}") public ResponseEntity<Author> getById(@PathVariable Integer id) { return ResponseEntity.ok(authorService.getAuthorById(id)); }
    @PostMapping public ResponseEntity<Author> create(@RequestBody Author author) { return new ResponseEntity<>(authorService.createAuthor(author), HttpStatus.CREATED); }
    @PutMapping("/{id}") public ResponseEntity<Author> update(@PathVariable Integer id, @RequestBody Author author) { return ResponseEntity.ok(authorService.updateAuthor(id, author)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Integer id) { authorService.deleteAuthor(id); return ResponseEntity.noContent().build(); }

    @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Author req) {
        Author author = authorService.login(req.getEmail(), req.getPassword());
        return author != null ? ResponseEntity.ok(author) : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }

    @GetMapping("/email/{email}") public ResponseEntity<Author> getByEmail(@PathVariable String email) { return ResponseEntity.ok(authorService.getByEmail(email)); }
    @GetMapping("/search") public ResponseEntity<List<Author>> search(@RequestParam String name) { return ResponseEntity.ok(authorService.searchByName(name)); }
    @GetMapping("/count") public ResponseEntity<Long> count() { return ResponseEntity.ok(authorService.countAuthors()); }
    @GetMapping("/recent") public ResponseEntity<List<Author>> recent() { return ResponseEntity.ok(authorService.getRecentAuthors()); }
}
