package taskManagementSystem;

	import java.util.ArrayList;

	class TaskManager {
	    private ArrayList<Task> tasks;

	    public TaskManager() {
	        this.tasks = new ArrayList<>();
	    }

	    public boolean addTask(Task newTask) {
	        for (Task existingTask : tasks) {
	            if (existingTask.getId() == newTask.getId()) {
	                return false; 
	            }
	        }
	        tasks.add(newTask);
	        return true; 
	    }
	    
	    public boolean removeTask(int taskId) {
	        for (Task task : tasks) {
	            if (task.getId() == taskId) {
	                tasks.remove(task);
	                return true; 
	            }
	        }
	        return false; 
	    }

	    public int getSize() {
	        return tasks.size();
	    }
	    
	    public String getAllTasks() {
	        String result = "";
	        for (Task task : tasks) {
	            result += task.toString() + "\n";
	        }
	        return result;
	    }
	}	