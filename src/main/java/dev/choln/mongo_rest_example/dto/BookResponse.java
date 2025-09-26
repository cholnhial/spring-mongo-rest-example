package dev.choln.mongo_rest_example.dto;

import dev.choln.mongo_rest_example.model.Book;

public record BookResponse(String id, String title, String author) {
    public static BookResponse from(Book book) {
        return new BookResponse(book.getId().toHexString(), book.getTitle(), book.getAuthor());
    }
}
