package com.banque_projet.banque.exception;

public class LegalArchivingException extends RuntimeException {

    public LegalArchivingException(String message) {
        super(message);
    }

    public LegalArchivingException(String message, Throwable cause) {
        super(message, cause);
    }
}