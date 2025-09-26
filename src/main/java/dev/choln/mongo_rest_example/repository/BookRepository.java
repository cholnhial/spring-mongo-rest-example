package dev.choln.mongo_rest_example.repository;

import dev.choln.mongo_rest_example.model.Book;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends MongoRepository<Book, ObjectId> {
    List<Book> findByTitleContainingIgnoreCase(String title);
}
