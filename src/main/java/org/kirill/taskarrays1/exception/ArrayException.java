package org.kirill.taskarrays1.exception;

public class ArrayException extends Exception {
    public ArrayException() {
        super();
    }

    public ArrayException(String message) {
        super(message);
    }

    public ArrayException(String massage, Throwable cause){
        super(massage,cause);
    }
}
