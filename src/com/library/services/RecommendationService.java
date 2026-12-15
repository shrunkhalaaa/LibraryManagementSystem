package com.library.services;

import com.library.entity.Book;
import com.library.interfaces.RecommendationStrategy;
import com.library.repository.BookRepository;

import java.util.List;

public class RecommendationService {

    private RecommendationStrategy recommendationStrategy;
    private BookRepository bookRepository;

    public RecommendationService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void setRecommendationStrategy(
            RecommendationStrategy recommendationStrategy) {

        this.recommendationStrategy = recommendationStrategy;
    }

    public List<Book> getRecommendations(Book selectedBook) {

        if (recommendationStrategy == null) {
            throw new IllegalStateException(
                    "Please select a recommendation strategy first!"
            );
        }

        return recommendationStrategy.recommend(
                selectedBook,
                bookRepository.getAllBooks()
        );
    }
}

