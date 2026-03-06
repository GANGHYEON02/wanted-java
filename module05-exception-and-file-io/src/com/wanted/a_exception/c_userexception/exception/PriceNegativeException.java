package com.wanted.a_exception.c_userexception.exception;

public class PriceNegativeException extends Throwable {

    public PriceNegativeException(String msg) {
        super(msg);
    }
}
