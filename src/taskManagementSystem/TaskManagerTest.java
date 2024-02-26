package taskManagementSystem;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TaskManagerTest {

    @Test
    void testAddRemovePersonalTask() {
        TaskManager taskManager = new TaskManager();
        PersonalTask personalTask = new PersonalTask(1, "Personal Task 1", "Personal Task Description");

        assertTrue(taskManager.addTask(personalTask));
        assertEquals(1, taskManager.size());
        assertEquals("Personal Task (ID: 1, Name: Personal Task 1, Description: Personal Task Description)", taskManager.getAllTasks().trim());

        assertTrue(taskManager.removeTask(1));
        assertEquals(0, taskManager.size());
    }

    @Test
    void testAddRemoveWorkTask() {
        TaskManager taskManager = new TaskManager();
        WorkTask workTask = new WorkTask(2, "Work Task 1", "Work Task Description");

        assertTrue(taskManager.addTask(workTask));
        assertEquals(1, taskManager.size());
        assertEquals("Work Task (ID: 2, Name: Work Task 1, Description: Work Task Description)", taskManager.getAllTasks().trim());

        assertTrue(taskManager.removeTask(2));
        assertEquals(0, taskManager.size());
    }

    @Test
    void testAddRemoveTeamWorkTask() {
        TaskManager taskManager = new TaskManager();
        TeamWorkTask teamWorkTask = new TeamWorkTask(3, "Team Work Task 1", "Team Work Task Description", "Team A");

        assertTrue(taskManager.addTask(teamWorkTask));
        assertEquals(1, taskManager.size());
        assertEquals("Team Work Task (ID: 3, Name: Team Work Task 1, Description: Team Work Task Description, Team Name: Team A)", taskManager.getAllTasks().trim());

        assertTrue(taskManager.removeTask(3));
        assertEquals(0, taskManager.size());
    }
}
