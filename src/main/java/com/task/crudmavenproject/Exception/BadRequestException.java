package com.task.crudmavenproject.Exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String msg) { super(msg); }
}