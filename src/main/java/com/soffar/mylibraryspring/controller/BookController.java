package com.soffar.mylibraryspring.controller;

import com.soffar.mylibraryspring.entity.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.soffar.mylibraryspring.service.BookService;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<Book>> getBooks()
    {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @PostMapping
    public ResponseEntity<Book> getBookByID(@RequestParam long id)
    {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PostMapping("/addbook")
    public ResponseEntity<Book> addBook(@RequestBody Book book)
    {
        return ResponseEntity.ok(bookService.addBook(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable long id,@RequestBody Book book)
    {
        return ResponseEntity.ok(bookService.updateBook(id,book));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<String> deleteBook(@PathVariable long id)
    {
        Book book = bookService.getBookById(id);

        bookService.deleteBook(id);

        String message = "Book deleted successfully: ID=" + book.getId() + ", Title='" + book.getTitle() + "'";
        return ResponseEntity.ok(message);
    }


}
