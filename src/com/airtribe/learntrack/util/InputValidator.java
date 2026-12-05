package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {
    public static String validateText(String value, String fieldName) {

        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(
                    fieldName + " cannot be empty."
            );
        }

        return value.trim();
    }

    public static int validatePositiveNumber(int value, String fieldName) {

        if (value <= 0) {
            throw new InvalidInputException(
                    fieldName + " must be greater than zero."
            );
        }

        return value;
    }
}
