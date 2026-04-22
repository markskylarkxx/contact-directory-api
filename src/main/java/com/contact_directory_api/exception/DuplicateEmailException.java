package com.contact_directory_api.exception;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email) {
        super("Contact with email '" + email + "' already exists");
    }
}
