package com.yurii.pavlenko;

/**
 * Simulates a database error where a null reference is accessed.
 */
public class Solution {
    public static void main(String[] args) {
        // Variable points to nothing (absence of an object)
        String secretAgentName = null;

        // Attempting to measure the length of "nothing"
        // This will trigger a NullPointerException
        int nameLength = secretAgentName.length();

        // This line will never be reached
        System.out.println("Agent name length: " + nameLength);
    }
}