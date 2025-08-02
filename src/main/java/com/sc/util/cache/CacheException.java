package com.sc.util.cache;

public class CacheException extends RuntimeException {

    public CacheException() {
        super();
    }

    public CacheException(final String message) {
        super(message);
    }

    public CacheException(final String message, final Throwable cause) {
        super(message, cause);
    }

    public CacheException(final Throwable cause) {
        super(cause);
    }
}
