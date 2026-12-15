package com.library.services;

import com.library.entity.Book;
import com.library.enums.BookStatus;
import com.library.repository.BookRepository;

import java.util.List;
import java.util.ArrayList;

public class InventoryService {

    private BookRepository bookRepository;

    public InventoryService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public int getTotalBooks() {
        return bookRepository.getAllBooks().size();
    }

    public int getAvailableBooks() {
        int count = 0;

        for (Book book : bookRepository.getAllBooks()) {
            if (book.getStatus() == BookStatus.AVAILABLE) {
                count++;
            }
        }

        return count;
    }

    public int getBorrowedBooks() {
        int count = 0;

        for (Book book : bookRepository.getAllBooks()) {
            if (book.getStatus() == BookStatus.BORROWED) {
                count++;
            }
        }

        return count;
    }



    public List<Book> getAvailableBookList() {

        List<Book> availableBooks = new ArrayList<>();

        for (Book book : bookRepository.getAllBooks()) {
            if (book.getStatus() == BookStatus.AVAILABLE) {
                availableBooks.add(book);
            }
        }

        return availableBooks;
    }

    public List<Book> getBorrowedBookList() {

        List<Book> borrowedBooks = new ArrayList<>();

        for (Book book : bookRepository.getAllBooks()) {
            if (book.getStatus() == BookStatus.BORROWED) {
                borrowedBooks.add(book);
            }
        }

        return borrowedBooks;
    }


    public List<Book> getAllBooks() {
        return bookRepository.getAllBooks();
    }
}

