package com.library.managment.model.dto.book;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class BookRequest {

    @NotBlank(message = "Book title is required")
    @Size(min = 2, max = 200)
    @Schema(description = "Book title", example = "Harry Potter")
    private String title;

    @NotBlank(message = "Book genre is required")
    @Size(min = 2, max = 200)
    private String genre;

    @NotNull(message = "Book price is required")
    @Positive(message = "Price must be more than zero")
    private Double price;

    @NotNull(message = "Book ID is required")
    @Positive(message = "ID must be more than zero")
    private Long authorId;

    public BookRequest(String title, String genre, Double price, Long authorId) {
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.authorId = authorId;
    }
}