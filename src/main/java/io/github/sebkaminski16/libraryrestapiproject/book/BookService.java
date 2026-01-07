package io.github.sebkaminski16.libraryrestapiproject.book;

import io.github.sebkaminski16.libraryrestapiproject.bookcopy.*;
import io.github.sebkaminski16.libraryrestapiproject.rent.Rent;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Transactional
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookMapper bookMapper;

    @Autowired
    private BookCopyMapper bookCopyMapper;

    private Book retrieveBookFromDb(Long id) {
        Optional<Book> book = bookRepository.findById(id);
        if(book.isEmpty()) throw new EntityNotFoundException();
        return book.get();
    }

    public List<BookDto> getAllBooks() {
        return bookMapper.mapBookListToBookDtoList(bookRepository.findAll());
    };

    public BookDto addBook(CreateBookDto createBookDto) {
        return bookMapper.mapBookToBookDto
                (bookRepository.save(
                        bookMapper.mapCreateBookDtoToBook(createBookDto)));
    };

    public BookDto getBook(Long id) {
        return bookMapper.mapBookToBookDto(retrieveBookFromDb(id));
    };

    public List<BookCopyDto> getBookCopies(Long id) {
          return bookCopyMapper.mapBookCopyListToBookCopyDtoList(
                  retrieveBookFromDb(id).getBookCopies()
          );
    };

    public BookCopyDto addBookCopy(Long id, CreateBookCopyDto createBookCopyDto) {
        Book book = retrieveBookFromDb(id);
        BookCopy bookCopy = bookCopyMapper.mapCreateBookCopyDtoToBookCopy(createBookCopyDto, book);
        book.getBookCopies().add(bookCopy);
        bookRepository.save(book);
        //THIS IS THE ONLY WAY IT WORKS!!!!!!!!!
        //bookCopy here still has id = null for some reason (even though cascading is set to ALL)
        return bookCopyMapper.mapBookCopyToBookCopyDto(book.getBookCopies().getLast());
    };

    public List<BookCopyDto> getAvailableBookCopies(Long id) {
        Book book = retrieveBookFromDb(id);
        Set<BookCopyStatus> prohibitedStatuses = new HashSet<>();
        prohibitedStatuses.add(BookCopyStatus.DESTROYED);
        prohibitedStatuses.add(BookCopyStatus.LOST);
        List<BookCopy> availableCopies = book.getBookCopies().stream()
                .filter((copy -> !prohibitedStatuses.contains(copy.getStatus()) && (copy.getRents().isEmpty()
                        || copy.getRents().stream()
                        .allMatch(rent -> rent.getReturnedOn() != null))))
                .toList();
        return bookCopyMapper.mapBookCopyListToBookCopyDtoList(availableCopies);
    }
}
