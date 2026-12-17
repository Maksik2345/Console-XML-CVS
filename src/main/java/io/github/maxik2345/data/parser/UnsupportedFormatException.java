package io.github.maxik2345.data.parser;

import java.io.Serial;

public final class UnsupportedFormatException extends Exception {
    @Serial
    private static final long serialVersionUID = 1L;

    public UnsupportedFormatException(String message) {
        super(message);
    }
}
