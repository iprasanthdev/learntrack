package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;
import java.util.Scanner;

public class InputValidator {

    public static int readInt(Scanner scanner) throws InvalidInputException {
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid number format. Please enter a valid integer.");
        }
    }

    public static String readString(Scanner scanner, boolean allowEmpty) throws InvalidInputException {
        String input = scanner.nextLine().trim();
        if (!allowEmpty && input.isEmpty()) {
            throw new InvalidInputException("Input cannot be empty.");
        }
        return input;
    }
}
