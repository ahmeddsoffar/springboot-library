package com.soffar.mylibraryspring.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.soffar.mylibraryspring.entity.Book;
import com.soffar.mylibraryspring.repository.BookRepository;
import java.util.List;


@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks()
    {
        return bookRepository.findAll();
    }

    public Book addBook(Book book)
    {
        return bookRepository.save(book);
    }

    public Book getBookById(long id){
        return bookRepository.findById(id).orElseThrow(()-> new RuntimeException("book not found"));
    }

    public Book updateBook(long id,Book book)
    {
        Book existingBook = bookRepository.findById(id).orElseThrow(()-> new RuntimeException("book not found"));
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setYear(book.getYear());
        return bookRepository.save(existingBook);
    }

    public void deleteBook(long id)
    {
        if (!bookRepository.existsById(id))
        {
            throw new RuntimeException("book not found");
        }
        bookRepository.deleteById(id);
    }


}
