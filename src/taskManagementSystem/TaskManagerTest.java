package taskManagementSystem;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TaskManagerTest {

	@Test
    void testAddTaskSuccess() {
        TaskManager taskManager = new TaskManager();
        Task task1 = new Task(1, "Task 1");

        assertTrue(taskManager.addTask(task1));
        assertEquals(1, taskManager.getSize());
        assertEquals("Task (Id = 1, name = Task 1, description = null)", taskManager.getAllTasks().trim());
	}
	
	@Test
    void testAddTaskFailure() {
        TaskManager taskManager = new TaskManager();
        Task task1 = new Task(1, "Task 1");
        Task task2 = new Task(1, "Task 2");

        assertTrue(taskManager.addTask(task1));
        assertFalse(taskManager.addTask(task2));
        assertEquals(1, taskManager.getSize());
    }
	
	@Test
    void testRemoveTaskSuccess() {
        TaskManager taskManager = new TaskManager();
        Task task1 = new Task(1, "Task 1");

        assertTrue(taskManager.addTask(task1));
        assertEquals(1, taskManager.getSize());

        assertTrue(taskManager.removeTask(1));
        assertEquals(0, taskManager.getSize());
    }
	
	@Test
    void testRemoveTaskFailure() {
        TaskManager taskManager = new TaskManager();
        assertFalse(taskManager.removeTask(1));
        assertEquals(0, taskManager.getSize());
    }
	
	@Test
    void testRemoveTaskWithMultipleTasks() {
        TaskManager taskManager = new TaskManager();
        Task task1 = new Task(1, "Task 1");
        Task task2 = new Task(2, "Task 2");

        assertTrue(taskManager.addTask(task1));
        assertTrue(taskManager.addTask(task2));
        assertEquals(2, taskManager.getSize());

        assertTrue(taskManager.removeTask(1));
        assertEquals(1, taskManager.getSize());
    }
}
