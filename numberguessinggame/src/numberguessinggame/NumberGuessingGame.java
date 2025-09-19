/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numberguessinggame;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        // Set the secret number
        int secretNumber = 7;
        
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Welcome message
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 10.");
        System.out.println("Can you guess what it is?");
        
        int guess = 0;
        boolean validInput;
        
        // Start the game loop
        do {
            validInput = true; // Assume input will be valid
            
            try {
                System.out.print("Enter your guess (1-10): ");
                
                // Get user input
                guess = scanner.nextInt();
                
                // Check if guess is within range
                if (guess < 1 || guess > 10) {
                    System.out.println("Please enter a number between 1 and 10.");
                    validInput = false;
                }
                
            } catch (InputMismatchException e) {
                System.out.println("That's not a valid number. Please try again.");
                scanner.next(); // Clear the invalid input
                validInput = false;
            }
            
            // Check if guess is correct (only if input was valid)
            if (validInput && guess != secretNumber) {
                System.out.println("Try again!");
            }
            
        } while (!validInput || guess != secretNumber); // Continue until correct guess
        
        // Congratulate the user
        System.out.println("Congratulations! You guessed it!");
        
        // Close the scanner
        scanner.close();
    }
}