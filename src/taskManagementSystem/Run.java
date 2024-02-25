package taskManagementSystem;
import java.util.Scanner;

public class Run  {
		
	public static void main(String[] args) {

		   Scanner scan = new Scanner(System.in);
	       TaskManager taskManager = new TaskManager(); 

	        while (true) {
	            System.out.println("WELCOME TO TASK MANAGEMENT SYSTEM\n"
	                    + "List\n"
	                    + "(a)Show all tasks\n"
	                    + "(b)Add new task\n"
	                    + "(c)Removing an existing task\n"
	                    + "(d)Exit the program\n"
	                    +"Please enter your choice");

	            String response = scan.next();

	            switch (response.toLowerCase()) {
	                case "a":
	                    System.out.println(taskManager.getAllTasks());
	                    break;
	                    
	                case "b":
	                    System.out.println("Enter task ID:");
	                    int taskId = scan.nextInt();
	                    scan.nextLine(); 
	                    System.out.println("Enter task name:");
	                    String taskName = scan.nextLine();
	                    System.out.println("Enter task description (optional):");
	                    String taskDescription = scan.nextLine();

	                    Task newTask = new Task(taskId, taskName, taskDescription);
	                    if (taskManager.addTask(newTask)) {
	                        System.out.println("Task added successfully!");
	                    } else {
	                        System.out.println("Task with the same ID already exists. Operation unsuccessful.");
	                    }
	                    break;
	                    
	                case "c":
	                    System.out.println("Enter the ID of the task to remove:");
	                    int removeTaskId = scan.nextInt();
	                    if (taskManager.removeTask(removeTaskId)) {
	                        System.out.println("Task removed successfully!");
	                    } else {
	                        System.out.println("Task with the given ID not found. Operation unsuccessful.");
	                    }
	                    break;
	                    
	                case "d":
	                    System.out.println("Exiting program. Goodbye!");
	                    scan.close();
	                    System.exit(0);
	                    
	                default:
	                    System.out.println("Invalid choice. Please enter a valid option.");
	            }
	        }
	}
}
	            