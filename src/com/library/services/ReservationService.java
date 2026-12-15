package com.library.services;

import com.library.entity.Book;
import com.library.entity.Patron;
import com.library.entity.Reservation;
import com.library.enums.BookStatus;
import com.library.repository.ReservationRepository;
import com.library.exception.ReservationNotFoundException;
import com.library.exception.BookNotFoundException;
import com.library.exception.PatronNotFoundException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.library.util.AppLogger;

public class ReservationService {

    private ReservationRepository reservationRepository;
    private int nextReservationId = 1;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public void reserveBook(Book book, Patron patron) {

        if (book == null) {
            throw new BookNotFoundException("Book not found!");
        }

        if (patron == null) {
            throw new PatronNotFoundException("Patron not found!");
        }

        if (book.getStatus() == BookStatus.AVAILABLE) {
            throw new IllegalStateException(
                    "This book is available. You can borrow it directly!"
            );
        }

        for (Reservation reservation :
                reservationRepository.getAllReservations()) {

            if (reservation.isActive()
                    && reservation.getBook().getIsbn().equals(book.getIsbn())
                    && reservation.getPatron().getPatronId() == patron.getPatronId()) {

                throw new IllegalArgumentException(
                        "You have already reserved this book!"
                );
            }
        }

        Reservation reservation = new Reservation(
                nextReservationId++,
                book,
                patron,
                LocalDate.now()
        );

        reservationRepository.addReservation(reservation);

        AppLogger.LOGGER.info(
                "Book reserved: " + book.getTitle()
                        + " by patron: " + patron.getName()
        );

        System.out.println("Book reserved successfully!");
    }

    public List<Reservation> getReservationsByPatron(int patronId) {

        List<Reservation> result = new ArrayList<>();

        for (Reservation reservation :
                reservationRepository.getAllReservations()) {

            if (reservation.getPatron().getPatronId() == patronId
                    && reservation.isActive()) {

                result.add(reservation);
            }
        }

        return result;
    }

    public void cancelReservation(int reservationId) {

        Reservation reservation =
                reservationRepository.findReservationById(reservationId);

        if (reservation == null || !reservation.isActive()) {
            throw new ReservationNotFoundException("Reservation not found!"+ reservationId);
        }

        reservation.setActive(false);

        AppLogger.LOGGER.info(
                "Reservation cancelled: " + reservation.getReservationId()
        );

        System.out.println("Reservation cancelled successfully!");
    }

    public List<Reservation> getAllReservations() {

        return reservationRepository.getAllReservations();
    }
}
