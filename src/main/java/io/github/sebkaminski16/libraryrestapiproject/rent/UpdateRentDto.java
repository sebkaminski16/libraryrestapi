package io.github.sebkaminski16.libraryrestapiproject.rent;

import io.github.sebkaminski16.libraryrestapiproject.bookcopy.BookCopyStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record UpdateRentDto(@NotNull LocalDate returnedOn, BookCopyStatus bookCopyStatus) {
}
