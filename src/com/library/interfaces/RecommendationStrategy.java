package com.library.interfaces;

import com.library.entity.Book;
import java.util.List;

public interface RecommendationStrategy {

    List<Book> recommend(Book selectedBook, List<Book> allBooks);

}

