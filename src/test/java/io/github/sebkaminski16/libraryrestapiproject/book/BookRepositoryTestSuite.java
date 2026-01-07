package io.github.sebkaminski16.libraryrestapiproject.book;

import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopy;
import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

@DataJpaTest
public class BookRepositoryTestSuite {

    @Autowired
    private BookRepository bookRepository;

    private Book generateBook() {
        Book book = new Book();
        book.setTitle("A book");
        book.setAuthor("John Doe");
        book.setReleaseYear((short)1999);
        return book;
    };

    @Test
    public void testCreateAndGetBook() {
        //given
        Book book = generateBook();
        //when
        bookRepository.save(book);
        Optional<Book> bookSavedOptional = bookRepository.findById(book.getId());
        //then
        assertTrue(bookSavedOptional.isPresent());
        Book bookSaved = bookSavedOptional.get();
        assertNotNull(bookSaved.getId());
        assertEquals(book.getTitle(), bookSaved.getTitle());
        assertEquals(book.getAuthor(), bookSaved.getAuthor());
        assertEquals(book.getReleaseYear(), bookSaved.getReleaseYear());
    };

    @Test
    public void testCreateAndGetBookCopy() {
        //given
        Book book = generateBook();
        bookRepository.save(book);
        BookCopy bookCopy = new BookCopy();
        bookCopy.setStatus(BookCopyStatus.IN_CIRCULATION);
        bookCopy.setBook(book);
        //when
        book.getBookCopies().add(bookCopy);
        bookRepository.save(book);
        List<BookCopy> bookCopies = bookRepository.findById(book.getId()).get().getBookCopies();
        //then
        assertNotNull(bookCopies);
        assertEquals(book.getBookCopies().size(), bookCopies.size());
        BookCopy bookCopyTested = bookCopies.getFirst();
        assertNotNull(bookCopyTested.getId());
        assertEquals(bookCopy.getStatus(), bookCopyTested.getStatus());
        assertEquals(bookCopy.getBook().getId(), bookCopyTested.getBook().getId());
    }
}
