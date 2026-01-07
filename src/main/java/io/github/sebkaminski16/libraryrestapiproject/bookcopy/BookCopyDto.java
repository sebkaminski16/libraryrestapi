package io.github.sebkaminski16.libraryrestapiproject.bookcopy;

public record BookCopyDto(Long id, Long bookId, BookCopyStatus status) {
}
