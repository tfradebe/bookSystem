package za.co.tfradebe.book.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import za.co.tfradebe.book.exception.BookNotFoundException;
import za.co.tfradebe.book.model.Book;
import za.co.tfradebe.book.respository.BookRepository;
import za.co.tfradebe.book.util.ISBNUtil;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public Book createBook(Book book) {
        book.setIsbn(ISBNUtil.generateIsbn());
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        var bookEntityOptional = bookRepository.findById(id);
        if (bookEntityOptional.isPresent()) {
            return bookRepository.save(book);
        }
        throw new BookNotFoundException("Book does not exists");
    }

    public Book findBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book does not exists"));
    }

    public List<Book> findAllBooks() {
        return bookRepository.findAll();
    }
}
