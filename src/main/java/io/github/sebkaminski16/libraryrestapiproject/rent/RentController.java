package io.github.sebkaminski16.libraryrestapiproject.rent;

import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyDto;
import io.github.sebkaminski16.libraryrestapiproject.reader.ReaderDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/rents")
public class RentController {

    @Autowired
    private RentService rentService;

    @GetMapping
    public ResponseEntity<List<RentDto>> getAllRents() {
        return ResponseEntity.ok(rentService.getAllRents());
    };

    @PostMapping
    public ResponseEntity<RentDto> addRent(@RequestBody @Valid CreateRentDto createRentDto) {
        return ResponseEntity.ok(rentService.addRent(createRentDto));
    };

    @GetMapping("/{id}")
    public ResponseEntity<RentDto> getRent(@PathVariable Long id) {
        return ResponseEntity.ok(rentService.getRent(id));
    };

    @PatchMapping("/{id}")
    public ResponseEntity<RentDto> updateRent(@PathVariable Long id, @RequestBody @Valid UpdateRentDto updateRentDto) {
        return ResponseEntity.ok(rentService.updateRent(id, updateRentDto));
    };

    @GetMapping("/{id}/bookCopy")
    public ResponseEntity<BookCopyDto> getBookCopy(@PathVariable Long id) {
        return ResponseEntity.ok(rentService.getBookCopy(id));
    };
    @GetMapping("/{id}/reader")
    public ResponseEntity<ReaderDto> getReader(@PathVariable Long id) {
        return ResponseEntity.ok(rentService.getReader(id));
    };

}
