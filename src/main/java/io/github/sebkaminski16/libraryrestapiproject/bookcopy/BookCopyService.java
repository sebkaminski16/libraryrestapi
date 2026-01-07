package io.github.sebkaminski16.libraryrestapiproject.bookcopy;

import io.github.sebkaminski16.libraryrestapiproject.book.BookDto;
import io.github.sebkaminski16.libraryrestapiproject.book.BookMapper;
import io.github.sebkaminski16.libraryrestapiproject.rent.RentDto;
import io.github.sebkaminski16.libraryrestapiproject.rent.RentMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookCopyService {

    @Autowired
    private BookCopyRepository bookCopyRepository;

    @Autowired
    private BookCopyMapper bookCopyMapper;

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private RentMapper rentMapper;

    public List<BookCopyDto> getBookCopies() {
        return bookCopyMapper.mapBookCopyListToBookCopyDtoList(bookCopyRepository.findAll());
    };

    private BookCopy retrieveBookCopyFromDb(Long id) {
        Optional<BookCopy> bookCopy = bookCopyRepository.findById(id);
        if(bookCopy.isEmpty()) throw new EntityNotFoundException();
        return bookCopy.get();
    };

    public BookCopyDto getBookCopy(Long id) {
        return bookCopyMapper.mapBookCopyToBookCopyDto(retrieveBookCopyFromDb(id));
    };

    public BookCopyDto updateBookCopy(Long id, UpdateBookCopyDto updateBookCopyDto) {
          BookCopy bookCopy = retrieveBookCopyFromDb(id);
          return bookCopyMapper.mapBookCopyToBookCopyDto(
                  bookCopyRepository.save(
                          bookCopyMapper.mapUpdateBookCopyDtoToBookCopy
                                  (updateBookCopyDto, bookCopy))
          );
    };

    public BookDto getBook(Long id) {
        return bookMapper.mapBookToBookDto(
                retrieveBookCopyFromDb(id).getBook());
    };

    public List<RentDto> getRents(Long id) {
        return rentMapper.mapRentListToRentDtoList(
                retrieveBookCopyFromDb(id).getRents()
        );
    };


}
