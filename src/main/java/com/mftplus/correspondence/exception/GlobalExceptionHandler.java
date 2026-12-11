package com.mftplus.correspondence.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {
    @ExceptionHandler(LetterNotFindException.class)
    public String handleLetterNotFindException(LetterNotFindException ex) {
        String message;
        if (ex.getClass().equals(LetterNotFindException.class)) {
            message = "No letter found";
        }
        return "error";
    }
}
