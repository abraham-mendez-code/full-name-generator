package com.pluralsight;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FullNameApplication {

    // Creating the scanner at the class level
    static Scanner userInput = new Scanner (System.in);

    // Regex to find one or more digits or one or more horizontal whitespace
    static String digits ="^[a-zA-Z- ]+$";

    // Compile the regular expression
    static Pattern pattern = Pattern.compile(digits);


    public static void main(String[] args) {

        String fullName = getFirstName() + getMiddleName() + getLastName() + getSuffix();

        System.out.printf("Full name: %s", fullName);

    }

    // Check if the input string is valid (no white space or numbers)
    public static boolean isValidInput(String input) {
        Matcher matcher = pattern.matcher(input);

        if (matcher.find()) {
            return true;
        } else {
            return false;
        }

    }

    public static String getFirstName() {

        boolean validated = false;
        String input = "";

        while (validated != true){

            System.out.println("Enter your first name: ");
            input = userInput.nextLine().trim();

            validated = isValidInput(input);

            if (!validated || input.isEmpty()) {
                System.out.println("Invalid entry. your first name cannot contain numbers, special characters or be blank.");
            }

        }

        return input + " ";
    }

    public static String getMiddleName() {

        boolean validated = false;
        String input = "";

        while (validated != true){

            System.out.println("Enter your middle name: ");
            input = userInput.nextLine().trim();

            validated = isValidInput(input);

            if (!validated) {
                System.out.println("Invalid entry, cannot contain numbers or special characters.");
            }

        }

        if (input.isEmpty()) {
            return "";
        } else {
            return input.toUpperCase().charAt(0) + ". ";
        }

    }

    public static String getLastName() {

        boolean validated = false;
        String input = "";

        while (validated != true){

            System.out.println("Enter your last name: ");
            input = userInput.nextLine().trim();

            validated = isValidInput(input);

            if (!validated) {
                System.out.println("Invalid entry, your last name cannot contain numbers, special characters or be blank.");
            }

        }

        return input;
    }

    public static String getSuffix() {

        boolean validated = false;
        String input = "";

        while (validated != true){

            System.out.println("Enter your suffix: ");
            input = userInput.nextLine().trim();

            validated = isValidInput(input);

            if (!validated) {
                System.out.println("Invalid entry, cannot contain numbers or special characters.");
            }

        }

        if (input.isEmpty()) {
            return "";
        } else {
            return ", " + input;
        }

    }

}
