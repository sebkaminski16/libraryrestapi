package io.github.sebkaminski16.libraryrestapiproject.rent;

import jakarta.validation.constraints.NotNull;

public record CreateRentDto(@NotNull Long bookCopyId, @NotNull Long readerId) {
}
