import java.util.*;
import java.io.*;
import java.time.LocalDate;

public class Main {
    static ArrayList<String> workouts = new ArrayList<>();
    static ArrayList<String> foods = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nWorkout and Nutrition Tracker");
            System.out.println("1. Log workout");
            System.out.println("2. View workouts");
            System.out.println("3. Log food");
            System.out.println("4. View nutrition");
            System.out.println("5. Delete workout");
            System.out.println("6. Delete food");
            System.out.println("7. Exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    logWorkout();
                    break;
                case "7":
                    return;
                default:
                    System.out.println("Option unavailable.");
            }
        }
    }

    static void logWorkout() {
        System.out.print("Exercise: ");
        String exercise = sc.nextLine();
        System.out.print("Weight: ");
        String weight = sc.nextLine();
        System.out.print("Sets: ");
        String sets = sc.nextLine();
        System.out.print("Reps: ");
        String reps = sc.nextLine();

        workouts.add(LocalDate.now() + " | " + exercise
                + " | Weight: " + weight
                + " | Sets: " + sets
                + " | Reps: " + reps);
        System.out.println("Workout added!");
    }
}
