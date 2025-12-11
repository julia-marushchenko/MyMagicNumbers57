/**
 *  Java program to find numbers dividable by 3.
 */

package com.numbers;

import java.util.*;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Create a list to store numbers
        List<Integer> list = new ArrayList<>();

        // Adding numbers to the list
        list.add(3);
        list.add(7);
        list.add(0);
        list.add(4);
        list.add(9);

        // Printing list to console
        System.out.println(list);

        // Finding numbers dividable by 3 and printing result to console
        for (int index = 0; index < list.size(); index++) {

            // Saving number to temporal value
            int tmp = list.get(index);

            // Condition
            if (tmp % 3 == 0) {

                // Printing the result
                System.out.println(tmp + " is dividable by 3.");

            } else {

                // Printing the result
                System.out.println(tmp + " is not dividable by 3.");

            }

        }
    }
}