package dev.choln.mongo_rest_example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BookRequest(
        @NotBlank(message = "Title is required")

        @Size(max = 200, message = "Title must not exceed 200 characters")

        String title,

        @NotBlank(message = "Author is required")
        
        String author

) {

}
