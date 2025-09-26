package dev.choln.mongo_rest_example.controller;

import dev.choln.mongo_rest_example.dto.BookRequest;
import dev.choln.mongo_rest_example.dto.BookResponse;
import dev.choln.mongo_rest_example.model.Book;
import dev.choln.mongo_rest_example.repository.BookRepository;
import jakarta.validation.Valid;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @PostMapping
    public ResponseEntity<BookResponse> createBook(@RequestBody @Valid BookRequest request) {
        Book book = new Book(request.title(), request.author());
        Book savedBook = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(BookResponse.from(savedBook));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        var books = bookRepository.findAll()
                .stream()
                .map(BookResponse::from)
                .toList();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable ObjectId id) {
        return bookRepository.findById(id)
                .map(BookResponse::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<List<BookResponse>> getBooksByTitle(@PathVariable String title) {
        List<BookResponse> books = bookRepository.findByTitleContainingIgnoreCase(title)
                .stream().map(BookResponse::from)
                .toList();

        return ResponseEntity.ok(books);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(@PathVariable ObjectId id, @RequestBody Book bookDetails) {
        return bookRepository.findById(id).map(book -> {
            book.setTitle(Optional.ofNullable(bookDetails.getTitle()).orElse(book.getTitle()));
            book.setAuthor(Optional.ofNullable(bookDetails.getAuthor()).orElse(book.getAuthor()));
            Book updatedBook = bookRepository.save(book);
            return ResponseEntity.ok(BookResponse.from(updatedBook));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable ObjectId id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
