package com.example.demo.utils;

import java.util.Optional;

import com.example.demo.exception.InvalidInputException;
import com.example.demo.exception.ResourceAlreadyExistsException;
import com.example.demo.exception.ResourceNotFoundException;

import java.util.function.Supplier;

public class OptionalExceptionUtils {

    public static <T> T orElseThrow(Optional<T> optional, Supplier<? extends RuntimeException> exceptionSupplier) {
        return optional.orElseThrow(exceptionSupplier);
    }

    public static <T> T orNotFound(Optional<T> optional, String message) {
        return optional.orElseThrow(() -> new ResourceNotFoundException(message));
    }

    public static <T> T orInvalid(Optional<T> optional, String message) {
        return optional.orElseThrow(() -> new InvalidInputException(message));
    }

    public static <T> T orAlreadyExists(Optional<T> optional, String message) {
        return optional.orElseThrow(() -> new ResourceAlreadyExistsException(message));
    }
}


