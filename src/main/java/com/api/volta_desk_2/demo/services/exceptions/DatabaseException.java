package com.api.volta_desk_2.demo.services.exceptions;

public class DatabaseException extends RuntimeException {
private static final long serialVersionUID = 1L;

public DatabaseException(String msg) {
super(msg);
}
}
