import java.util.Random;
import java.util.Scanner;

/**
 * Lab_09_ArrayStuff
 * Implements Lab 9: Arrays (and more Looping)
 *
 * Assumptions:
 * - SafeInput.java is present in the same package and provides:
 *   public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
 *   If you don't have SafeInput, a fallback is used.
 */
public class Lab_09_ArrayStuff {

    // Fallback SafeInput-like helper if SafeInput isn't available.
    // If you have your SafeInput.java, remove or ignore this helper and call SafeInput.getRangedInt(...)
    public static int getRangedIntFallback(Scanner pipe, String prompt, int low, int high) {
        int val;
        while (true) {
            System.out.print(prompt + " [" + low + "-" + high + "]: ");
            if (pipe.hasNextInt()) {
                val = pipe.nextInt();
                pipe.nextLine(); // consume rest of line
                if (val >= low && val <= high) {
                    return val;
                } else {
                    System.out.println("Value must be between " + low + " and " + high + ". Try again.");
                }
            } else {
                System.out.println("Invalid input; please enter an integer.");
                pipe.nextLine(); // discard invalid token
            }
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // Task 1: Declare array of 100 ints
        int[] dataPoints = new int[100];
        System.out.println("Task 1: Created int[] dataPoints with length " + dataPoints.length);

        // Task 2: Initialize each element with random 1..100
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1; // 1..100
        }
        System.out.println("Task 2: Initialized dataPoints with random values (1-100).");

        // Task 3: Display values separated by " | "
        System.out.println("Task 3: dataPoints contents:");
        for (int i = 0; i < dataPoints.length; i++) {
            if (i < dataPoints.length - 1) {
                System.out.print(dataPoints[i] + " | ");
            } else {
                System.out.print(dataPoints[i]); // no trailing separator for last item
            }
        }
        System.out.println(); // newline after the line of values

        // Task 4: Sum and average
        int sum = 0;
        for (int v : dataPoints) {
            sum += v;
        }
        double average = (double) sum / dataPoints.length;
        System.out.println("Task 4: The sum of the dataPoints array is: " + sum + ".");
        System.out.printf("Task 4: The average of the dataPoints array is: %.2f.%n", average);

        // Part 2 - Task 5: Prompt user for an int 1..100 (first search value)
        System.out.println("Task 5: Enter a value to count in the array.");
        int searchVal1;
        // Try to use SafeInput if available, otherwise fallback:
        try {
            // If SafeInput class exists and has getRangedInt(Scanner,String,int,int)
            Class<?> si = Class.forName("SafeInput");
            // We assume signature: SafeInput.getRangedInt(Scanner,String,int,int)
            searchVal1 = (int) si.getMethod("getRangedInt", Scanner.class, String.class, int.class, int.class)
                    .invoke(null, in, "Enter a value to count", 1, 100);
        } catch (Exception e) {
            // fallback
            searchVal1 = getRangedIntFallback(in, "Enter a value to count", 1, 100);
        }

        // Task 6: Count occurrences of searchVal1
        int count = 0;
        for (int v : dataPoints) {
            if (v == searchVal1) {
                count++;
            }
        }
        System.out.println("Task 6: The value " + searchVal1 + " was found " + count + " time(s) in dataPoints.");

        // Task 7: Prompt user again and find first occurrence (short-circuit)
        System.out.println("Task 7: Enter a value to find its first occurrence in the array.");
        int searchVal2;
        try {
            Class<?> si = Class.forName("SafeInput");
            searchVal2 = (int) si.getMethod("getRangedInt", Scanner.class, String.class, int.class, int.class)
                    .invoke(null, in, "Enter a value to find first occurrence", 1, 100);
        } catch (Exception e) {
            searchVal2 = getRangedIntFallback(in, "Enter a value to find first occurrence", 1, 100);
        }

        int foundIndex = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchVal2) {
                foundIndex = i;
                break; // short-circuit on first found
            }
        }
        if (foundIndex >= 0) {
            System.out.println("Task 7: The value " + searchVal2 + " was found at array index " + foundIndex + ".");
        } else {
            System.out.println("Task 7: The value " + searchVal2 + " was NOT found in dataPoints.");
        }

        // Task 8: Find minimum and maximum in the array
        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("Task 8: The minimum value in dataPoints is: " + min + ".");
        System.out.println("Task 8: The maximum value in dataPoints is: " + max + ".");

        // Task 9: Use static getAverage method (defined below)
        System.out.printf("Task 9: Average of dataPoints is: %.2f%n", getAverage(dataPoints));

        System.out.println("Lab complete. Remember to take screenshots as required and rename your submission file per instructions.");
        in.close();
    }

    /**
     * Task 9: static method to return average of int array values as double.
     * Signature in textbook used int[]
     */
    public static double getAverage(int values[]) {
        if (values == null || values.length == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int v : values) {
            sum += v;
        }
        return (double) sum / values.length;
    }
}