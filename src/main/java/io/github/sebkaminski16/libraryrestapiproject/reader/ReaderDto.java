package io.github.sebkaminski16.libraryrestapiproject.reader;

import java.time.LocalDate;

public record ReaderDto(Long id, String name, String surname, LocalDate joinedOn) {
}
