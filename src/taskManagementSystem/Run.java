package taskManagementSystem;
import java.util.Scanner;

public class Run {

    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {
            TaskManager taskManager = new TaskManager();
            System.out.println("Welcome to Task Management System.");

            while (true) {
                System.out.println("List:");
                System.out.println("[a] Show all current tasks");
                System.out.println("[b] Add a Personal task");
                System.out.println("[c] Add a Work task");
                System.out.println("[d] Add a Team Work task");
                System.out.println("[e] Remove an existing Task");
                System.out.println("[f] Exit the program");

                String choice = scan.nextLine().toLowerCase();

                switch (choice) {
                    case "a":
                        System.out.println("Showing all current tasks...");
                        System.out.println(taskManager.getAllTasks()); // Call a method to show all current tasks
                        break;
                    case "b":
                        addPersonalTask(scan, taskManager);  // Call method to add a new personal task
                        break;
                    case "c":
                        addWorkTask(scan, taskManager);     // Call method to add a new work task
                        break;
                    case "d":
                        addTeamWorkTask(scan, taskManager);  // Call method to add a new team work task
                        break;
                    case "e":
                        removeTask(scan, taskManager);       // Call method to remove a task
                        break;
                    case "f":
                        System.out.println("Exiting the program.");
                        return; // Exit the program
                    default:
                        System.out.println("Invalid choice. Please enter a valid option.");
                }
            }
        }
    }

    private static void addPersonalTask(Scanner scan, TaskManager taskManager) {
        System.out.println("Enter personal task details:");
        System.out.print("Task ID: ");
        int id = scan.nextInt();
        scan.nextLine(); 
        
        System.out.print("Task Name: ");
        String name = scan.nextLine();

        System.out.print("Task Description (optional): ");
        String description = scan.nextLine();

        PersonalTask task = new PersonalTask(id, name, description);
        if (taskManager.add(task)) {
            System.out.println("Personal Task added successfully.");
        } else {
            System.out.println("Failed to add personal task. Task with the same ID already exists.");
        }
    }

    private static void addWorkTask(Scanner scan, TaskManager taskManager) {
        System.out.println("Enter work task details:");
        System.out.print("Task ID: ");
        int id = scan.nextInt();
        scan.nextLine(); 

        System.out.print("Task Name: ");
        String name = scan.nextLine();

        System.out.print("Task Description (optional): ");
        String description = scan.nextLine();

        WorkTask task = new WorkTask(id, name, description);
        if (taskManager.add(task)) {
            System.out.println("Work Task added successfully.");
        } else {
            System.out.println("Failed to add work task. Task with the same ID already exists.");
        }
    }

    private static void addTeamWorkTask(Scanner scan, TaskManager taskManager) {
        System.out.println("Enter team work task details:");
        System.out.print("Task ID: ");
        int id = scan.nextInt();
        scan.nextLine(); 

        System.out.print("Task Name: ");
        String name = scan.nextLine();

        System.out.print("Task Description (optional): ");
        String description = scan.nextLine();

        System.out.print("Team Name: ");
        String teamName = scan.nextLine();

        TeamWorkTask task = new TeamWorkTask(id, name, description, teamName);
        if (taskManager.add(task)) {
            System.out.println("Team Work Task added successfully.");
        } else {
            System.out.println("Failed to add team work task. Task with the same ID already exists.");
        }
    }

    private static void removeTask(Scanner scan, TaskManager taskManager) {
        System.out.println("Enter ID of the task to remove:");
        int id = scan.nextInt();
        scan.nextLine(); 

        if (taskManager.removeTask(id)) {
            System.out.println("Task removed successfully.");
        } else {
            System.out.println("Failed to remove task. Task with the given ID not found.");
        }
    }
}
	            