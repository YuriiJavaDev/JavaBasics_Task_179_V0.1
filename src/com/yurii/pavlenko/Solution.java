package com.yurii.pavlenko;

/**
 * RPG game utility for converting player input to gold amounts with exception handling.
 */
public class Solution {

    public static void main(String[] args) {
        try {
            // Simulating invalid player input for gold exchange
            int gold = convertToGoldAmount("invalid_amount");
            System.out.println("Gold amount: " + gold);
        } catch (NumberFormatException e) {
            // Handling the conversion error and providing feedback
            System.out.println("Player Error: Invalid value entered. Number conversion error.");
        }
    }

    /**
     * Converts player input string to an integer gold amount.
     * @param playerInput the string entered by the player
     * @return the parsed integer value
     * @throws NumberFormatException if the string is not a valid integer
     */
    public static int convertToGoldAmount(String playerInput) throws NumberFormatException {
        // Attempt to parse the string using Integer.parseInt
        return Integer.parseInt(playerInput);
    }
}