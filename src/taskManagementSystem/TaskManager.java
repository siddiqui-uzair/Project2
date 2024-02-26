package taskManagementSystem;

import java.util.ArrayList;

class TaskManager extends ArrayList<Task> {

    public TaskManager() {
    }

    public boolean addTask(Task newTask) {
        if (containsTaskWithId(newTask.getId())) {
            return false;
        }
        add(newTask);
        return true;
    }

    public boolean removeTask(int taskId) {
        ArrayList<Task> tasksToRemove = new ArrayList<>();

        for (Task task : this) {
            if (task.getId() == taskId) {
                tasksToRemove.add(task);
            }
        }

        for (Task taskToRemove : tasksToRemove) {
            remove(taskToRemove);
        }

        return !tasksToRemove.isEmpty();
    }

    public String getAllTasks() {
        String result = "";
        for (Task task : this) {
            result += task + "\n";
        }
        return result;
    }

    private boolean containsTaskWithId(int taskId) {

    	for (Task task : this) {
            if (task.getId() == taskId) {
                return true;
            }
        }
        return false;
    }
}
