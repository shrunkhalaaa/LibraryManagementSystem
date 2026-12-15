package com.library.util;

public class InputValidator {

    public static void validateBookDetails(
            String title,
            String author,
            String isbn,
            int publicationYear) {

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty!");
        }

        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty!");
        }

        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be empty!");
        }

        if (publicationYear <= 0) {
            throw new IllegalArgumentException("Invalid publication year!");
        }
    }


    public static void validatePatronDetails(
            String name,
            String email,
            String phoneNumber) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron name cannot be empty!");
        }

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address!");
        }

        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty!");
        }
    }
}
