package com.api.volta_desk_2.demo.services.exceptions;

public class ResourceNotFoundException extends RuntimeException {
private static final long serialVersionUID = 1L;

public ResourceNotFoundException(Object id) {
super("Recurso nao encontrado. Id: " + id);
}
}
