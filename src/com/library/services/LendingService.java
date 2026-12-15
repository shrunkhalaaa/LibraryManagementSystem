package com.library.services;

import com.library.entity.Book;
import com.library.entity.Patron;
import com.library.entity.Loan;
import com.library.enums.BookStatus;
import com.library.repository.LoanRepository;
import com.library.repository.BookRepository;
import com.library.repository.PatronRepository;
import com.library.notification.NotificationManager;
import com.library.util.AppLogger;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

import com.library.exception.BookNotAvailableException;
import com.library.exception.PatronNotFoundException;
import com.library.exception.BookNotFoundException;
import com.library.exception.LoanNotFoundException;
import com.library.exception.BookNotFoundException;

public class LendingService {

    private LoanRepository loanRepository;
    private BookRepository bookRepository;
    private PatronRepository patronRepository;
    private NotificationManager notificationManager;
    private int nextLoanId = 1;

    public LendingService(LoanRepository loanRepository, BookRepository bookRepository, PatronRepository patronRepository, NotificationManager notificationManager) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.notificationManager= notificationManager;
    }



    public void borrowBook(String isbn, int patronId) {

        Book book = bookRepository.findBookByIsbn(isbn);

        if (book == null) {
            throw new BookNotFoundException("Book not found!");
        }

        Patron patron = patronRepository.findPatronById(patronId);

        if (book == null) {
            throw new IllegalArgumentException("Book not found!");
        }

        if (patron == null) {
            throw new PatronNotFoundException("Patron not found!");
        }

        borrowBook(book, patron);
    }

    // Borrow a book

    public void borrowBook(Book book, Patron patron) {

        if (patron == null) {
            throw new PatronNotFoundException("Patron not found!");
        }

        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null!");
        }

        if (book == null) {
            throw new BookNotFoundException("Book not found!");
        }

        if (book.getStatus() == BookStatus.BORROWED) {
            throw new BookNotAvailableException(
                    "This book is already borrowed!"
            );
        }

        Loan loan = new Loan(
                nextLoanId++,
                book,
                patron,
                LocalDate.now()
        );

        loanRepository.addLoan(loan);

        AppLogger.LOGGER.info(
                "Book borrowed: " + book.getTitle()
                        + " by patron: " + patron.getName()
        );


        book.setStatus(BookStatus.BORROWED);

        System.out.println("Book borrowed successfully!");
    }


    // Return a book

    public void returnBook(int loanId) {

        Loan loan = loanRepository.findLoanById(loanId);

        if (loan == null) {
            throw new LoanNotFoundException("Loan not found!"+ loanId);
        }

        if (loan.getReturnDate() != null) {
            throw new IllegalStateException("Book has already been returned!");
        }

        loan.setReturnDate(LocalDate.now());

        loan.getBook().setStatus(BookStatus.AVAILABLE);

        AppLogger.LOGGER.info(
                "Book returned: " + loan.getBook().getTitle()
                        + " by patron: " + loan.getPatron().getName()
        );


        notificationManager.notifyObservers("The book " + loan.getBook().getTitle() + " is now available!");

        System.out.println("Book returned successfully!");
    }



    public List<Loan> getBorrowingHistory(int patronId) {

        List<Loan> history = new ArrayList<>();

        for (Loan loan : loanRepository.getAllLoans()) {

            if (loan.getPatron().getPatronId() == patronId) {
                history.add(loan);
            }
        }

        return history;
    }


    public List<Loan> getAllLoans() {
        return loanRepository.getAllLoans();
    }
}

