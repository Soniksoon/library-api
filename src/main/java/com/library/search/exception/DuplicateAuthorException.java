package com.library.search.exception;

public class DuplicateAuthorException extends RuntimeException {

    public DuplicateAuthorException(String name) {
        super("Author \"" + name + "\" already exists");
    }

}
