package com.library.services;

import com.library.entity.Patron;
import com.library.repository.PatronRepository;
import com.library.exception.PatronNotFoundException;
import com.library.util.InputValidator;
import com.library.util.AppLogger;

import java.util.List;

public class PatronService {

    private PatronRepository patronRepository;

    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }

    public void addPatron(Patron patron) {
        InputValidator.validatePatronDetails(
                patron.getName(),
                patron.getEmail(),
                patron.getPhoneNumber()
        );

        patronRepository.addPatron(patron);
        AppLogger.LOGGER.info("New patron registered: " + patron.getName());

        System.out.println("Patron added successfully!");
    }

    public List<Patron> getAllPatrons() {
        return patronRepository.getAllPatrons();
    }

    public Patron findPatronById(int patronId) {
        return patronRepository.findPatronById(patronId);
    }

    public void updatePatron(int patronId, String newName,
                             String newEmail, String newPhoneNumber) {

        Patron patron = patronRepository.findPatronById(patronId);

        if (patron != null) {
            throw new PatronNotFoundException("Patron not found!");
        }

        InputValidator.validatePatronDetails(
                newName,
                newEmail,
                newPhoneNumber
        );

            patron.setName(newName);
            patron.setEmail(newEmail);
            patron.setPhoneNumber(newPhoneNumber);

            AppLogger.LOGGER.info("Patron information updated: " + patron.getName());

            System.out.println("Patron updated succesfully");
    }

    public void removePatron(int patronId) {
        Patron patron = patronRepository.findPatronById(patronId);

        if (patron != null) {
            patronRepository.removePatron(patron);
        }
    }
}
