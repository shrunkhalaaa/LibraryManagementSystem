package com.library.repository;
import com.library.entity.Book;
import java.util.ArrayList;
import java.util.List;

import java.util.HashSet;
import java.util.Set;

import java.util.HashMap;
import java.util.Map;

public class BookRepository {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public Set<String> getAllIsbns() {

        Set<String> isbns = new HashSet<>();

        for (Book book : books) {
            isbns.add(book.getIsbn());
        }

        return isbns;
    }

    public Map<String, Integer> getBookCountByAuthor() {

        Map<String, Integer> authorCounts = new HashMap<>();

        for (Book book : books) {

            String author = book.getAuthor();

            authorCounts.put(
                    author,
                    authorCounts.getOrDefault(author, 0) + 1
            );
        }

        return authorCounts;
    }
}
