package io.github.sebkaminski16.libraryrestapiproject.book;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BookMapper {

    public BookDto mapBookToBookDto(Book book) {
        return new BookDto(book.getId(), book.getTitle(), book.getAuthor(), book.getReleaseYear());
    };

    public List<BookDto> mapBookListToBookDtoList(List<Book> books) {
        List<BookDto> bookDtos = new ArrayList<>();
        for(Book book : books) {
            bookDtos.add(mapBookToBookDto(book));
        }
        return bookDtos;
    }

    public Book mapCreateBookDtoToBook(CreateBookDto createBookDto) {
        Book book = new Book();
        book.setTitle(createBookDto.title());
        book.setAuthor(createBookDto.author());
        book.setReleaseYear(createBookDto.releaseYear());
        return book;
    };
}
