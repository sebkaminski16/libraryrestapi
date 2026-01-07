package io.github.sebkaminski16.libraryrestapiproject.rent;

import io.github.sebkaminski16.libraryrestapiproject.book.Book;
import io.github.sebkaminski16.libraryrestapiproject.book.BookRepository;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopy;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyStatus;
import io.github.sebkaminski16.libraryrestapiproject.reader.Reader;
import io.github.sebkaminski16.libraryrestapiproject.reader.ReaderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.Optional;

@SpringBootTest
public class RentRepositoryTestSuite {

    @Autowired
    private RentRepository rentRepository;

    //needed to create a reader
    @Autowired
    private ReaderRepository readerRepository;

    //needed to create a book, so that it is possible to create a book copy
    @Autowired
    private BookRepository bookRepository;

    @Test
    public void testCreateAndGetRent() {
        //given
        Reader reader = new Reader();
        reader.setName("John");
        reader.setSurname("Doe");
        reader.setJoinedOn(LocalDate.now());
        readerRepository.save(reader);
        Book book = new Book();
        book.setTitle("A title");
        book.setAuthor("John Doe");
        book.setReleaseYear((short)1999);
        BookCopy bookCopy = new BookCopy();
        bookCopy.setStatus(BookCopyStatus.IN_CIRCULATION);
        bookCopy.setBook(book);
        book.getBookCopies().add(bookCopy);
        bookRepository.save(book);
        Rent rent = new Rent();
        rent.setReader(reader);
        rent.setBookCopy(bookCopy);
        rent.setRentedOn(LocalDate.now());
        rentRepository.save(rent);
        //when
        Optional<Rent> rentSavedOptional = rentRepository.findById(rent.getId());
        //then
        assertTrue(rentSavedOptional.isPresent());
        Rent rentSaved = rentSavedOptional.get();
        assertEquals(rent.getId(), rentSaved.getId());
        assertEquals(rent.getReader().getId(), rentSaved.getReader().getId());
        assertEquals(rent.getBookCopy().getId(), rentSaved.getBookCopy().getId());
        assertEquals(rent.getRentedOn(), rentSaved.getRentedOn());
    };

    @Test
    public void testUpdateRent() {
        //given
        Reader reader = new Reader();
        reader.setName("John");
        reader.setSurname("Doe");
        reader.setJoinedOn(LocalDate.now());
        readerRepository.save(reader);
        Book book = new Book();
        book.setTitle("A title");
        book.setAuthor("John Doe");
        book.setReleaseYear((short)1999);
        BookCopy bookCopy = new BookCopy();
        bookCopy.setStatus(BookCopyStatus.IN_CIRCULATION);
        bookCopy.setBook(book);
        book.getBookCopies().add(bookCopy);
        bookRepository.save(book);
        Rent rent = new Rent();
        rent.setReader(reader);
        rent.setBookCopy(bookCopy);
        rent.setRentedOn(LocalDate.now());
        rentRepository.save(rent);
        //when
        LocalDate returnDate = LocalDate.of(2060, 5, 10);
        rent.setReturnedOn(returnDate);
        rentRepository.save(rent);
        Rent rentUpdated = rentRepository.findById(rent.getId()).get();
        //then
        assertNotNull(rentUpdated);
        assertEquals(rent.getId(), rentUpdated.getId());
        assertEquals(rent.getReader().getId(), rentUpdated.getReader().getId());
        assertEquals(rent.getBookCopy().getId(), rentUpdated.getBookCopy().getId());
        assertNotEquals(rent.getRentedOn(), rentUpdated.getReturnedOn());
        assertEquals(returnDate, rentUpdated.getReturnedOn());
    };
}
