package com.library.services;

import com.library.entity.Book;
import com.library.repository.BookRepository;
import java.util.ArrayList;
import com.library.exception.BookNotFoundException;
import com.library.util.InputValidator;
import com.library.util.AppLogger;
import com.library.exception.DuplicateBookException;

import java.util.List;

public class BookService {

    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {

        InputValidator.validateBookDetails(
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear()
                );

        if (bookRepository.getAllIsbns().contains(book.getIsbn())) {
            throw new DuplicateBookException(
                    "A book with this ISBN already exists!"
            );
        }

        bookRepository.addBook(book);
        AppLogger.LOGGER.info("Book added: " + book.getTitle());

        System.out.println("Book added succesfully");
    }

    public List<Book> getAllBooks() {
        return bookRepository.getAllBooks();
    }

    public Book searchBookByIsbn(String isbn) {
        return bookRepository.findBookByIsbn(isbn);
    }


    public void removeBook(String isbn) {

        Book book = bookRepository.findBookByIsbn(isbn);

        if (book == null) {
            throw new BookNotFoundException("Book not found!");
        }

        bookRepository.removeBook(book);

        AppLogger.LOGGER.info("Book removed: " + book.getTitle());

        System.out.println("Book removed successfully!");
    }


    public List<Book> searchBooksByTitle(String title) {
        List<Book> result = new ArrayList<>();

        for (Book book : bookRepository.getAllBooks()) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                result.add(book);
            }
        }

        return result;
    }

    public List<Book> searchBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();

        for (Book book : bookRepository.getAllBooks()) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        return result;
    }

    public void updateBook(String isbn, String newTitle,
                           String newAuthor, int newPublicationYear) {

        Book book = bookRepository.findBookByIsbn(isbn);

        if (book != null) {
            throw new BookNotFoundException("Book Not Found");
        }

        InputValidator.validateBookDetails(
                newTitle,
                newAuthor,
                isbn,
                newPublicationYear
        );

            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            book.setPublicationYear(newPublicationYear);

            AppLogger.LOGGER.info("Book updated: " + book.getTitle());

            System.out.println("Book updated succesfully");
    }












}

