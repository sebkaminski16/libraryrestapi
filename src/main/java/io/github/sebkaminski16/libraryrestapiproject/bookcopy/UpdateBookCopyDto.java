package io.github.sebkaminski16.libraryrestapiproject.bookcopy;

import jakarta.validation.constraints.NotNull;

//yes, same as CreateBookCopyDto
//so not sure if needed
public record UpdateBookCopyDto(@NotNull BookCopyStatus status) {
}
