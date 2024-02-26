package taskManagementSystem;

public class WorkTask extends Task {
	
 public WorkTask(int id, String name, String description) {
     super(id, name, description);
 }
 @Override
 public String toString() {
     return "Work Task (ID: " + getId() + ", Name: " + getName() + ", Description: " + getDescription() + ")";
 }
 public void remindUser() {
     System.out.println("Reminder: Work task '" + getName() + "' needs attention.");
 }
}


