package com.mycompany.myapp.modules.account.domain.exception;

public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException(String email) {
        super("L'adresse email " + email + " est déjà utilisée.");
    }
}
