package io.github.sebkaminski16.libraryrestapiproject.bookcopy;

import io.github.sebkaminski16.libraryrestapiproject.book.BookDto;
import io.github.sebkaminski16.libraryrestapiproject.book.BookService;
import io.github.sebkaminski16.libraryrestapiproject.rent.RentDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookCopies")
public class BookCopyController {

    @Autowired
    private BookCopyService bookCopyService;

    @GetMapping
    public ResponseEntity<List<BookCopyDto>> getAllBookCopies() {
        return ResponseEntity.ok(bookCopyService.getBookCopies());
    };

    @GetMapping("/{id}")
    public ResponseEntity<BookCopyDto> getBookCopy(@PathVariable Long id) {
        return ResponseEntity.ok(bookCopyService.getBookCopy(id));
    };

    @PatchMapping("/{id}")
    public ResponseEntity<BookCopyDto>
    updateBookCopy(@PathVariable Long id, @RequestBody @Valid UpdateBookCopyDto updateBookCopyDto) {
          return ResponseEntity.ok(bookCopyService.updateBookCopy(id, updateBookCopyDto));
    };

    @GetMapping("/{id}/book")
    public ResponseEntity<BookDto> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookCopyService.getBook(id));
    };

    @GetMapping("/{id}/rents")
    public ResponseEntity<List<RentDto>> getRents(@PathVariable Long id) {
          return ResponseEntity.ok(bookCopyService.getRents(id));
    };
}
