package io.github.sebkaminski16.libraryrestapiproject.book;

import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyDto;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.CreateBookCopyDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    };

    @PostMapping
    public ResponseEntity<BookDto> addBook(@RequestBody @Valid CreateBookDto createBookDto) {
        return ResponseEntity.ok(bookService.addBook(createBookDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBook(id));
    };

    @GetMapping("/{id}/bookCopies")
    public ResponseEntity<List<BookCopyDto>> getBookCopies(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookCopies(id));
    };

    @PostMapping("/{id}/bookCopies")
    public ResponseEntity<BookCopyDto> addBookCopy(@RequestBody @Valid CreateBookCopyDto createBookCopyDto, @PathVariable Long id) {
        return ResponseEntity.ok(bookService.addBookCopy(id, createBookCopyDto));
    };

    @GetMapping("/{id}/availability")
    public ResponseEntity<List<BookCopyDto>> getAvailableToRentBookCopies(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getAvailableBookCopies(id));
    };
}
