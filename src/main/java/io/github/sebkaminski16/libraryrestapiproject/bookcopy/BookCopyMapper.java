package io.github.sebkaminski16.libraryrestapiproject.bookcopy;

import io.github.sebkaminski16.libraryrestapiproject.book.Book;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookCopyMapper {

    public BookCopyDto mapBookCopyToBookCopyDto(BookCopy bookCopy) {
        return new BookCopyDto(bookCopy.getId(), bookCopy.getBook().getId(), bookCopy.getStatus());
    };

    public List<BookCopyDto> mapBookCopyListToBookCopyDtoList(List<BookCopy> bookCopies) {
        List<BookCopyDto> bookCopyDtos = new ArrayList<>();
        for(BookCopy bookCopy : bookCopies) {
            bookCopyDtos.add(mapBookCopyToBookCopyDto(bookCopy));
        }
        return bookCopyDtos;
    }

    public BookCopy mapCreateBookCopyDtoToBookCopy(CreateBookCopyDto createBookCopyDto, Book book) {
        BookCopy bookCopy = new BookCopy();
        bookCopy.setBook(book);
        bookCopy.setStatus(createBookCopyDto.status());
        return bookCopy;
    };

    public BookCopy mapUpdateBookCopyDtoToBookCopy(UpdateBookCopyDto updateBookCopyDto, BookCopy bookCopy) {
        bookCopy.setStatus(updateBookCopyDto.status());
        return bookCopy;
    };
}
