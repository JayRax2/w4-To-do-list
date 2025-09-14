import java.util.ArrayList;
import java.util.Scanner;

public class TodoListApp {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== To-Do List Program ===");
        System.out.println("Available commands: add <task>, list, remove <number>, exit");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            String[] parts = input.split(" ", 2);
            String command = parts[0].toLowerCase();

            switch (command) {
                case "add":
                    if (parts.length < 2 || parts[1].trim().isEmpty()) {
                        System.out.println("Please provide a task. Example: add Read Chapter 5");
                    } else {
                        tasks.add(parts[1].trim());
                        System.out.println("Task added: " + parts[1].trim());
                    }
                    break;

                case "list":
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks in the list.");
                    } else {
                        System.out.println("All tasks:");
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case "remove":
                    if (parts.length < 2) {
                        System.out.println("Please provide the task number. Example: remove 2");
                    } else {
                        try {
                            int index = Integer.parseInt(parts[1].trim()) - 1;
                            if (index >= 0 && index < tasks.size()) {
                                String removed = tasks.remove(index);
                                System.out.println("Task removed: " + removed);
                            } else {
                                System.out.println("Invalid task number.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Task number must be an integer. Example: remove 2");
                        }
                    }
                    break;

                case "exit":
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Unknown command: " + command);
                    System.out.println("Available commands: add <task>, list, remove <number>, exit");
            }
        }
    }
}
