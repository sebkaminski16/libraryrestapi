package io.github.sebkaminski16.libraryrestapiproject.rent;

import java.time.LocalDate;

public record RentDto(Long id, Long bookCopyId, Long readerId, LocalDate rentedOn, LocalDate returnedOn) {
}
