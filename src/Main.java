import java.util.*;
import java.io.*;
import java.time.LocalDate;

public class Main {

    static ArrayList<String> workouts = new ArrayList<>();
    static ArrayList<String> foods = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        load("workouts.txt", workouts); 
        load("foods.txt", foods); 

        while (true) {
            System.out.println("\nWorkout and Nutrition Tracker");
            System.out.println("1. Log workout");
            System.out.println("2. View workouts");
            System.out.println("3. Log food");
            System.out.println("4. View nutrition");
            System.out.println("5. Delete workout");
            System.out.println("6. Delete food");
            System.out.println("7. Save and exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    logWorkout();
                    break;
                case "2":
                    view(workouts);
                    break;
                case "3":
                    logFood();
                    break;
                case "4":
                    view(foods); 
                    break;
                case "5":
                    delete(workouts);
                    break;
                case "6":
                    delete(foods);
                    break;
                case "7":
                    save("workouts.txt", workouts);
                    save("foods.txt", foods);
                    System.out.println("Progress saved!");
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

    static void logFood() {
        System.out.print("Food: ");
        String food = sc.nextLine();
        System.out.print("Calories: ");
        String calories = sc.nextLine();
        System.out.print("Protein: ");
        String protein = sc.nextLine();
        System.out.print("Carbs: ");
        String carbs = sc.nextLine();
        System.out.print("Fat: ");
        String fat = sc.nextLine();

        foods.add(LocalDate.now() + " | " + food
            + " | Calories: " + calories
            + " | Protein: " + protein
            + " | Carbs: " + carbs
            + " | Fat: " + fat);
        System.out.println("Food added!"); 
    }

    static void view(ArrayList<String> entries) {

        if (entries.isEmpty()) {
            System.out.println("No entries yet.");
        }

        for (int i = 0; i < entries.size(); i++) {
            System.out.println((i + 1) + ". " + entries.get(i));
        }

    }

    static void delete(ArrayList<String> entries) {
        if (entries.isEmpty()) {
            System.out.println("No entries to delete.");
            return;
        }

        view(entries);
        System.out.print("Entry number to delete: ");

        try {
            int index = Integer.parseInt(sc.nextLine()) - 1;
            entries.remove(index);
            System.out.println("Entry deleted.");
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Invalid entry.");
        }
    }

    static void save(String filename, ArrayList<String> entries) {
        try (PrintWriter writer = new PrintWriter(filename)) {
            for (String entry : entries) {
                writer.println(entry);
            }
        } catch (IOException e) {
            System.out.println("Could not save file.");
        }
    }

    static void load(String filename, ArrayList<String> entries) {
        try (Scanner reader = new Scanner(new File(filename))) {
            while (reader.hasNextLine()) {
                entries.add(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            // First time running the program.
        }
    }
}
