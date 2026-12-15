package com.library.strategy;

import com.library.entity.Book;
import com.library.interfaces.RecommendationStrategy;
import java.util.ArrayList;
import java.util.List;

public class SameAuthorStrategy implements RecommendationStrategy {

    @Override
    public List<Book> recommend(Book selectedBook, List<Book> allBooks) {

        List<Book> recommendations = new ArrayList<>();

        for (Book book : allBooks) {

            if (book.getAuthor().equalsIgnoreCase(selectedBook.getAuthor())
                    && !book.getIsbn().equals(selectedBook.getIsbn())) {

                recommendations.add(book);
            }
        }

        return recommendations;
    }
}

