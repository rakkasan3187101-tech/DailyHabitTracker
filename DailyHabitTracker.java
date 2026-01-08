// DailyHabitTracker.java
// A console-based Java program to help users track daily habits over a number of days.

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class DailyHabitTracker {

    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner input = new Scanner(System.in);

        // Greet the user
        System.out.println("Welcome to the Daily Habit Tracker!");

        // Ask for the user's name
        System.out.print("Enter your name: ");
        String userName = input.nextLine();

        // Ask how many habits the user wants to track
        int habitCount = 0;
        while (true) {
            try {
                System.out.print("How many habits would you like to track? ");
                habitCount = input.nextInt();
                input.nextLine(); // Clear newline
                break;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                input.nextLine(); // Clear invalid input
            }
        }

        // Store habit names
        ArrayList<String> habits = new ArrayList<>();
        for (int i = 0; i < habitCount; i++) {
            System.out.print("Enter the name of habit #" + (i + 1) + ": ");
            habits.add(input.nextLine());
        }

        // Ask how many days to track
        int totalDays = 0;
        while (true) {
            try {
                System.out.print("How many days would you like to track your habits? ");
                totalDays = input.nextInt();
                input.nextLine(); // Clear newline
                break;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                input.nextLine();
            }
        }

        // Initialize habit log (2D list)
        ArrayList<ArrayList<Boolean>> habitLog = new ArrayList<>();

        // Collect daily habit data
        for (int day = 1; day <= totalDays; day++) {
            System.out.println("\nDay " + day + ":");
            ArrayList<Boolean> dailyLog = new ArrayList<>();

            for (String habit : habits) {
                System.out.print("Did you complete '" + habit + "' today? (yes/no): ");
                String response = input.nextLine().trim().toLowerCase();

                if (response.equals("yes")) {
                    dailyLog.add(true);
                } else if (response.equals("no")) {
                    dailyLog.add(false);
                } else {
                    System.out.println("Invalid input. Marking as missed entry.");
                    dailyLog.add(false);
                }
            }

            habitLog.add(dailyLog);
        }

        // Display summary
        System.out.println("\nSummary for " + userName + ":");

        for (int i = 0; i < habits.size(); i++) {
            String habitName = habits.get(i);
            int completedCount = 0;
            int validDays = 0;

            for (ArrayList<Boolean> daily : habitLog) {
                if (i < daily.size()) {
                    if (daily.get(i)) {
                        completedCount++;
                    }
                    validDays++;
                }
            }

            int completionRate = (int) ((completedCount * 100.0) / validDays);
            System.out.println(habitName + ": " + completedCount + "/" + validDays + " days completed (" + completionRate + "%)");

            if (completionRate == 100) {
                System.out.println("Excellent consistency!");
            } else if (completionRate >= 70) {
                System.out.println("Great job! Keep it up!");
            } else if (completionRate >= 40) {
                System.out.println("You're getting there. Try to stay consistent.");
            } else {
                System.out.println("Let’s work on building that habit!");
            }
        }

        System.out.println("\nThank you for using the Daily Habit Tracker!");
        input.close();
    }
}
