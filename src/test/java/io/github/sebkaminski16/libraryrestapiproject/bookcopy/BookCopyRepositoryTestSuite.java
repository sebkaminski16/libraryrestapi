package io.github.sebkaminski16.libraryrestapiproject.bookcopy;

import io.github.sebkaminski16.libraryrestapiproject.book.Book;
import io.github.sebkaminski16.libraryrestapiproject.book.BookRepository;
import io.github.sebkaminski16.libraryrestapiproject.reader.Reader;
import io.github.sebkaminski16.libraryrestapiproject.reader.ReaderRepository;
import io.github.sebkaminski16.libraryrestapiproject.rent.Rent;
import io.github.sebkaminski16.libraryrestapiproject.rent.RentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

//only testing operations that are used in the API (getting, updating, NOT adding)
@DataJpaTest
public class BookCopyRepositoryTestSuite {

    @Autowired
    private BookCopyRepository bookCopyRepository;

    //needed for creating a book copy
    @Autowired
    private BookRepository bookRepository;

    //needed for creating a rent
    @Autowired
    private RentRepository rentRepository;

    //needed for creating a rent
    @Autowired
    private ReaderRepository readerRepository;

    private Book book;

    @BeforeEach
    public void createABook() {
        Book book = new Book();
        book.setTitle("A book");
        book.setAuthor("John Doe");
        book.setReleaseYear((short)1999);
        this.book = book;
        bookRepository.save(book);
    }

    @Test
    public void testGetBookCopy() {
        //given (existing book)
        BookCopy bookCopy = new BookCopy();
        bookCopy.setBook(book);
        bookCopy.setStatus(BookCopyStatus.IN_CIRCULATION);
        bookCopyRepository.save(bookCopy);
        //when
        Optional<BookCopy> bookCopySavedOptional = bookCopyRepository.findById(bookCopy.getId());
        //then
        assertTrue(bookCopySavedOptional.isPresent());
        BookCopy bookCopySaved = bookCopySavedOptional.get();
        assertNotNull(bookCopySaved.getId());
        assertEquals(bookCopy.getBook().getId(), bookCopySaved.getBook().getId());
        assertEquals(bookCopy.getStatus(), bookCopySaved.getStatus());
    };

    @Test
    public void testUpdateBookCopy() {
        //given (existing book)
        BookCopy bookCopy = new BookCopy();
        bookCopy.setStatus(BookCopyStatus.IN_CIRCULATION);
        bookCopy.setBook(book);
        bookCopyRepository.save(bookCopy);
        //when
        bookCopy.setStatus(BookCopyStatus.LOST);
        bookCopyRepository.save(bookCopy);
        BookCopy bookCopyUpdated = bookCopyRepository.findById(bookCopy.getId()).get();
        //then
        assertNotNull(bookCopyUpdated);
        assertEquals(bookCopy.getStatus(), bookCopyUpdated.getStatus());
    };

    @Test
    public void testGetRents() {
        //given (existing book)
        BookCopy bookCopy = new BookCopy();
        bookCopy.setStatus(BookCopyStatus.IN_CIRCULATION);
        bookCopy.setBook(book);
        bookCopyRepository.save(bookCopy);
        Reader reader = new Reader();
        reader.setName("John");
        reader.setSurname("Doe");
        reader.setJoinedOn(LocalDate.now());
        readerRepository.save(reader);
        Rent rent = new Rent();
        rent.setBookCopy(bookCopy);
        rent.setReader(reader);
        rent.setRentedOn(LocalDate.now());
        rentRepository.save(rent);
        bookCopy.getRents().add(rent);
        bookCopyRepository.save(bookCopy);
        //when
        List<Rent> rents = bookCopyRepository.findById(bookCopy.getId()).get().getRents();
        //then
        assertNotNull(rents);
        assertFalse(rents.isEmpty());
    };

    @Test
    public void testGetBook() {
        //given (existing book)
        BookCopy bookCopy = new BookCopy();
        bookCopy.setStatus(BookCopyStatus.IN_CIRCULATION);
        bookCopy.setBook(book);
        bookCopyRepository.save(bookCopy);
        //when
        Book book = bookCopyRepository.findById(bookCopy.getId()).get().getBook();
        //then
        assertNotNull(book);
        assertEquals(this.book.getId(), book.getId());
        assertEquals(this.book.getTitle(), book.getTitle());
        assertEquals(this.book.getAuthor(), book.getAuthor());
        assertEquals(this.book.getReleaseYear(), book.getReleaseYear());
    }
}
