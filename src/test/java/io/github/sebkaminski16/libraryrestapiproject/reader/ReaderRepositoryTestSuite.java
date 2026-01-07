package io.github.sebkaminski16.libraryrestapiproject.reader;

import io.github.sebkaminski16.libraryrestapiproject.book.Book;
import io.github.sebkaminski16.libraryrestapiproject.book.BookRepository;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopy;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyStatus;
import io.github.sebkaminski16.libraryrestapiproject.rent.Rent;
import io.github.sebkaminski16.libraryrestapiproject.rent.RentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@DataJpaTest
public class ReaderRepositoryTestSuite {

    @Autowired
    private ReaderRepository readerRepository;

    //needed to test getting RENTS
    @Autowired
    private BookRepository bookRepository;

    //needed to test getting RENTS
    @Autowired
    private RentRepository rentRepository;

    private Reader generateReader(String name, String surname) {
        Reader reader = new Reader();
        reader.setName(name);
        reader.setSurname(surname);
        reader.setJoinedOn(LocalDate.now());
        return reader;
    };

    @Test
    public void testCreateAndGetReader() {
        //given
        Reader reader = generateReader("John", "Doe");
        //when
        readerRepository.save(reader);
        Optional<Reader> savedReaderOptional = readerRepository.findById(reader.getId());
        //then
        assertTrue(savedReaderOptional.isPresent());
        Reader savedReader = savedReaderOptional.get();
        assertNotNull(savedReader.getId());
        assertEquals(reader.getName(), savedReader.getName());
        assertEquals(reader.getSurname(), savedReader.getSurname());
        assertEquals(reader.getJoinedOn(), savedReader.getJoinedOn());
    }

    @Test
    public void testGetReaderRents() {
        //given
        Reader reader = generateReader("John", "Doe");
        readerRepository.save(reader);
        Book book = new Book();
        book.setTitle("A story");
        book.setAuthor("Jane Doe");
        book.setReleaseYear((short) 1924);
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
        reader.getRents().add(rent);
        readerRepository.save(reader);
        Optional<Reader> readerSaved = readerRepository.findById(reader.getId());
        //when
        List<Rent> rents = readerSaved.get().getRents();
        //then
        assertNotNull(rents);
        assertFalse(rents.isEmpty());
    };
}
