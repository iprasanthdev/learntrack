package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class InputValidator {

    public static int readInt(Scanner scanner) throws InvalidInputException {
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid number format. Please enter a valid integer.");
        } catch (NoSuchElementException | IllegalStateException e) {
            throw new InvalidInputException("Error reading input. Please try again.");
        }
    }

    public static String readString(Scanner scanner, boolean allowEmpty) throws InvalidInputException {
        try {
            String input = scanner.nextLine().trim();
            if (!allowEmpty && input.isEmpty()) {
                throw new InvalidInputException("Input cannot be empty.");
            }
            return input;
        } catch (NoSuchElementException | IllegalStateException e) {
            throw new InvalidInputException("Error reading input. Please try again.");
        }
    }
}
