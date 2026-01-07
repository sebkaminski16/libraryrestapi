package io.github.sebkaminski16.libraryrestapiproject.reader;

import io.github.sebkaminski16.libraryrestapiproject.rent.RentDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/readers")
public class ReaderController {

    @Autowired
    private ReaderService readerService;

    @GetMapping
    public ResponseEntity<List<ReaderDto>> getAllReaders() {
        return ResponseEntity.ok(readerService.getAllReaders());
    };

    @PostMapping
    public ResponseEntity<ReaderDto> addReader(@RequestBody @Valid CreateReaderDto createReaderDto) {
          return ResponseEntity.ok(readerService.addReader(createReaderDto));
    };

    @GetMapping("/{id}")
    public ResponseEntity<ReaderDto> getReader(@PathVariable Long id) {
        return ResponseEntity.ok(readerService.getReader(id));
    };

    @GetMapping("/{id}/rents")
    public ResponseEntity<List<RentDto>> getReaderRents(@PathVariable Long id) {
        return ResponseEntity.ok(readerService.getReaderRents(id));
    };
}
