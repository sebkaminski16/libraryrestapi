package io.github.sebkaminski16.libraryrestapiproject.reader;

import jakarta.validation.constraints.NotNull;

public record CreateReaderDto(@NotNull String name, @NotNull String surname) {
}
