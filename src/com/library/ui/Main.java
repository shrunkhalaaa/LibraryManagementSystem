package com.library.ui;

import com.library.entity.*;
import com.library.repository.*;
import com.library.services.*;
import com.library.notification.*;
import com.library.factory.NotificationFactory;
import com.library.interfaces.NotificationObserver;
import com.library.strategy.SameAuthorStrategy;
import com.library.strategy.SameYearStrategy;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    // Repositories
    private static final BookRepository bookRepository =
            new BookRepository();

    private static final PatronRepository patronRepository =
            new PatronRepository();

    private static final LoanRepository loanRepository =
            new LoanRepository();

    private static final ReservationRepository reservationRepository =
            new ReservationRepository();

    // Notification setup
    private static final NotificationManager notificationManager =
            new NotificationManager();

    // Services
    private static final BookService bookService =
            new BookService(bookRepository);

    private static final PatronService patronService =
            new PatronService(patronRepository);

    private static final LendingService lendingService =
            new LendingService(
                    loanRepository,
                    bookRepository,
                    patronRepository,
                    notificationManager
            );

    private static final InventoryService inventoryService =
            new InventoryService(bookRepository);

    private static final ReservationService reservationService =
            new ReservationService(reservationRepository);

    private static final RecommendationService recommendationService =
            new RecommendationService(bookRepository);

    public static void main(String[] args) {

        NotificationObserver observer =
                NotificationFactory.createNotification("EMAIL");

        notificationManager.addObserver(observer);

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Book Management");
            System.out.println("2. Patron Management");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. View Borrowing History");
            System.out.println("6. Inventory Management");
            System.out.println("7. Book Reservations");
            System.out.println("8. Book Recommendations");
            System.out.println("9. View All Loans");
            System.out.println("10. Exit");

            choice = readInt("Enter your choice: ");

            try {
                switch (choice) {

                    case 1:
                        bookMenu();
                        break;

                    case 2:
                        patronMenu();
                        break;

                    case 3:
                        borrowBook();
                        break;

                    case 4:
                        returnBook();
                        break;

                    case 5:
                        viewBorrowingHistory();
                        break;

                    case 6:
                        viewInventory();
                        break;

                    case 7:
                        reservationMenu();
                        break;

                    case 8:
                        recommendBooks();
                        break;

                    case 9:
                        viewAllLoans();
                        break;

                    case 10:
                        System.out.println("Thank you for using the library!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 10);

        scanner.close();
    }

    // BOOK MANAGEMENT

    private static void bookMenu() {

        int choice;

        do {
            System.out.println("\n===== BOOK MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by ISBN");
            System.out.println("4. Search Books by Title");
            System.out.println("5. Search Books by Author");
            System.out.println("6. Update Book");
            System.out.println("7. Remove Book");
            System.out.println("8. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    String title = readText("Enter title: ");
                    String author = readText("Enter author: ");
                    String isbn = readText("Enter ISBN: ");
                    int year = readInt("Enter publication year: ");

                    Book book = new Book(title, author, isbn, year);
                    bookService.addBook(book);
                    break;

                case 2:
                    for (Book b : bookService.getAllBooks()) {
                        System.out.println(
                                b.getTitle() + " | "
                                        + b.getAuthor() + " | "
                                        + b.getIsbn() + " | "
                                        + b.getStatus()
                        );
                    }
                    break;

                case 3:
                    String searchIsbn = readText("Enter ISBN: ");
                    Book found = bookService.searchBookByIsbn(searchIsbn);

                    if (found == null) {
                        System.out.println("Book not found!");
                    } else {
                        System.out.println(found.getTitle());
                    }
                    break;

                case 4:
                    String searchTitle = readText("Enter title: ");

                    for (Book b : bookService.searchBooksByTitle(searchTitle)) {
                        System.out.println(b.getTitle() + " - " + b.getAuthor());
                    }
                    break;

                case 5:
                    String searchAuthor = readText("Enter author: ");

                    for (Book b : bookService.searchBooksByAuthor(searchAuthor)) {
                        System.out.println(b.getTitle() + " - " + b.getAuthor());
                    }
                    break;

                case 6:
                    String updateIsbn = readText("Enter ISBN: ");
                    String newTitle = readText("Enter new title: ");
                    String newAuthor = readText("Enter new author: ");
                    int newYear = readInt("Enter new publication year: ");

                    bookService.updateBook(
                            updateIsbn, newTitle, newAuthor, newYear
                    );
                    break;

                case 7:
                    String removeIsbn = readText("Enter ISBN: ");
                    bookService.removeBook(removeIsbn);
                    break;

                case 8:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);
    }

    // PATRON MANAGEMENT

    private static void patronMenu() {

        int choice;

        do {
            System.out.println("\n===== PATRON MANAGEMENT =====");
            System.out.println("1. Register Patron");
            System.out.println("2. View All Patrons");
            System.out.println("3. Search Patron");
            System.out.println("4. Update Patron");
            System.out.println("5. Remove Patron");
            System.out.println("6. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    int id = readInt("Enter patron ID: ");
                    String name = readText("Enter name: ");
                    String email = readText("Enter email: ");
                    String phone = readText("Enter phone: ");

                    patronService.addPatron(
                            new Patron(id, name, email, phone)
                    );
                    break;

                case 2:
                    for (Patron p : patronService.getAllPatrons()) {
                        System.out.println(
                                p.getPatronId() + " | "
                                        + p.getName() + " | "
                                        + p.getEmail()
                        );
                    }
                    break;

                case 3:
                    int searchId = readInt("Enter patron ID: ");
                    Patron patron = patronService.findPatronById(searchId);

                    if (patron == null) {
                        System.out.println("Patron not found!");
                    } else {
                        System.out.println(patron.getName());
                    }
                    break;

                case 4:
                    int updateId = readInt("Enter patron ID: ");
                    String updatedName = readText("Enter new name: ");
                    String updatedEmail = readText("Enter new email: ");
                    String updatedPhone = readText("Enter new phone: ");

                    patronService.updatePatron(
                            updateId,
                            updatedName,
                            updatedEmail,
                            updatedPhone
                    );
                    break;

                case 5:
                    int deleteId = readInt("Enter patron ID: ");
                    patronService.removePatron(deleteId);
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // BORROW BOOK

    private static void borrowBook() {

        String isbn = readText("Enter book ISBN: ");
        int patronId = readInt("Enter patron ID: ");

        lendingService.borrowBook(isbn, patronId);
    }

    // RETURN BOOK

    private static void returnBook() {

        int loanId = readInt("Enter loan ID: ");

        lendingService.returnBook(loanId);
    }

    // BORROWING HISTORY

    private static void viewBorrowingHistory() {

        int patronId = readInt("Enter patron ID: ");

        List<Loan> history =
                lendingService.getBorrowingHistory(patronId);

        for (Loan loan : history) {
            System.out.println(
                    loan.getBook().getTitle()
                            + " | Borrowed: " + loan.getCheckoutDate()
                            + " | Returned: " + loan.getReturnDate()
            );
        }

        if (history.isEmpty()) {
            System.out.println("No borrowing history found.");
        }
    }

    // INVENTORY

    private static void viewInventory() {

        System.out.println("\n===== INVENTORY =====");

        System.out.println(
                "Total books: " + inventoryService.getTotalBooks()
        );

        System.out.println(
                "Available books: " + inventoryService.getAvailableBooks()
        );

        System.out.println(
                "Borrowed books: " + inventoryService.getBorrowedBooks()
        );
    }

    // RESERVATIONS

    private static void reservationMenu() {

        int choice;

        do {
            System.out.println("\n===== RESERVATIONS =====");
            System.out.println("1. Reserve Book");
            System.out.println("2. View All Reservations");
            System.out.println("3. View Patron Reservations");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    String isbn = readText("Enter book ISBN: ");
                    int patronId = readInt("Enter patron ID: ");

                    Book book = bookRepository.findBookByIsbn(isbn);
                    Patron patron = patronRepository.findPatronById(patronId);

                    reservationService.reserveBook(book, patron);
                    break;

                case 2:
                    for (Reservation r :
                            reservationService.getAllReservations()) {

                        System.out.println(
                                r.getReservationId() + " | "
                                        + r.getBook().getTitle() + " | "
                                        + r.getPatron().getName() + " | "
                                        + r.isActive()
                        );
                    }
                    break;

                case 3:
                    int id = readInt("Enter patron ID: ");

                    for (Reservation r :
                            reservationService.getReservationsByPatron(id)) {

                        System.out.println(
                                r.getReservationId() + " | "
                                        + r.getBook().getTitle()
                        );
                    }
                    break;

                case 4:
                    int reservationId =
                            readInt("Enter reservation ID: ");

                    reservationService.cancelReservation(reservationId);
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // RECOMMENDATIONS

    private static void recommendBooks() {

        String isbn = readText("Enter a book ISBN: ");

        Book selectedBook = bookRepository.findBookByIsbn(isbn);

        if (selectedBook == null) {
            System.out.println("Book not found!");
            return;
        }

        System.out.println("1. Recommend by same author");
        System.out.println("2. Recommend by same publication year");

        int choice = readInt("Enter choice: ");

        if (choice == 1) {
            recommendationService.setRecommendationStrategy(
                    new SameAuthorStrategy()
            );
        } else if (choice == 2) {
            recommendationService.setRecommendationStrategy(
                    new SameYearStrategy()
            );
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        List<Book> recommendations =
                recommendationService.getRecommendations(selectedBook);

        System.out.println("\n===== RECOMMENDED BOOKS =====");

        if (recommendations.isEmpty()) {
            System.out.println("No recommendations found.");
        }

        for (Book b : recommendations) {
            System.out.println(b.getTitle() + " - " + b.getAuthor());
        }
    }

    // VIEW ALL LOANS

    private static void viewAllLoans() {

        for (Loan loan : lendingService.getAllLoans()) {

            System.out.println(
                    "Loan ID: " + loan.getLoanId()
                            + " | Book: " + loan.getBook().getTitle()
                            + " | Patron: " + loan.getPatron().getName()
                            + " | Checkout: " + loan.getCheckoutDate()
                            + " | Return: " + loan.getReturnDate()
            );
        }
    }

    // INPUT HELPERS

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

