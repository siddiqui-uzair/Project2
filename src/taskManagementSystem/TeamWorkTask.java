package taskManagementSystem;

public class TeamWorkTask extends WorkTask {
 private String teamName;

 public TeamWorkTask(int id, String name, String description, String teamName) {
     super(id, name, description);
     this.teamName = teamName;
 }

 @Override
 public String toString() {
     return "Team Work Task (ID: " + getId() + ", Name: " + getName() + ", Description: " + getDescription() + ", Team Name: " + teamName + ")";
 }
 
 public void remindUser() {
     System.out.println("Reminder: Team work task '" + getName() + "' for team '" + teamName + "' needs attention.");
 }
}
