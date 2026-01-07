package io.github.sebkaminski16.libraryrestapiproject.bookcopy;

//no bookId, because it's added only from book's side (POST /books/{bookId}/bookCopies)
//maybe this dto should be in "books" package?
public record CreateBookCopyDto(BookCopyStatus status) {
}
