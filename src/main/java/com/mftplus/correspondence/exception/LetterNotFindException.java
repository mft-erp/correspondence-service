package com.mftplus.correspondence.exception;

import java.util.UUID;

public class LetterNotFindException extends RuntimeException {
    public LetterNotFindException(String message) {
        super(message);
    }

    public LetterNotFindException(UUID uuid) {super("letter with uuid " + uuid +" not found");
    }
}
