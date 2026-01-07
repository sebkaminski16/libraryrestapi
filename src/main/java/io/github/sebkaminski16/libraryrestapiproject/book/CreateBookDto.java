package io.github.sebkaminski16.libraryrestapiproject.book;

import jakarta.validation.constraints.NotNull;

public record CreateBookDto(@NotNull String title, @NotNull String author, @NotNull short releaseYear) {
}
