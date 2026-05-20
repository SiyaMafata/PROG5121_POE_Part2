/*
 * Reference: Farrell, J. (2018). Java Programming. 10th ed. Chapter 8 (Arrays)
 * Reference: Farrell, J. (2018). Java Programming. 10th ed. Chapter 13 (File I/O)
 */

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {
    
    private ArrayList<Task> tasks;
    private String currentUser;
    private static final String SAVE_FILE = "tasks_data.txt";
    
    /**
     * Constructor - Initializes task list and loads saved data
     * @param username - Currently logged in user
     */
    public TaskManager(String username) {
        this.tasks = new ArrayList<>();
        this.currentUser = username;
        loadTasksFromFile();
    }
    
    /**
     * Adds a new task to the system
     * @param task - Task object to add
     * @return true if task was added successfully
     */
    public boolean addTask(Task task) {
        if (task.isValidTaskName() && task.isValidTaskDescription() && 
            task.isValidTaskDuration()) {
            tasks.add(task);
            saveTasksToFile(); // Auto-save after adding
            return true;
        }
        return false;
    }
    
    /**
     * Returns all tasks in the system
     * @return ArrayList of all tasks
     */
    public ArrayList<Task> getAllTasks() {
        return tasks;
    }
    
    /**
     * Returns tasks assigned to the current user
     * @return ArrayList of user's tasks
     */
    public ArrayList<Task> getMyTasks() {
        ArrayList<Task> myTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getAssignedUser().equals(currentUser)) {
                myTasks.add(task);
            }
        }
        return myTasks;
    }
    
    /**
     * Returns tasks with a specific status
     * @param status - Status to filter by ("Pending", "In Progress", "Completed")
     * @return ArrayList of tasks with that status
     */
    public ArrayList<Task> getTasksByStatus(String status) {
        ArrayList<Task> filteredTasks = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTaskStatus().equals(status)) {
                filteredTasks.add(task);
            }
        }
        return filteredTasks;
    }
    
    /**
     * Finds a task by its ID
     * @param taskId - The task ID to search for
     * @return Task object if found, null otherwise
     */
    public Task findTaskById(int taskId) {
        for (Task task : tasks) {
            if (task.getTaskId() == taskId) {
                return task;
            }
        }
        return null;
    }
    
    /**
     * Updates the status of a task
     * @param taskId - ID of task to update
     * @param newStatus - New status
     * @return true if update successful, false otherwise
     */
    public boolean updateTaskStatus(int taskId, String newStatus) {
        Task task = findTaskById(taskId);
        if (task != null) {
            boolean updated = task.updateStatus(newStatus);
            if (updated) {
                saveTasksToFile();
            }
            return updated;
        }
        return false;
    }
    
    /**
     * Deletes a task by its ID
     * @param taskId - ID of task to delete
     * @return true if deletion successful, false otherwise
     */
    public boolean deleteTask(int taskId) {
        Task task = findTaskById(taskId);
        if (task != null) {
            tasks.remove(task);
            saveTasksToFile();
            return true;
        }
        return false;
    }
    
    /**
     * Displays all tasks in a formatted list
     */
    public void displayAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("\n📋 No tasks found in the system.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(55));
        System.out.println("              ALL TASKS (" + tasks.size() + ")");
        System.out.println("=".repeat(55));
        
        for (Task task : tasks) {
            System.out.println(task.displayTask());
        }
    }
    
    /**
     * Displays only the current user's tasks
     */
    public void displayMyTasks() {
        ArrayList<Task> myTasks = getMyTasks();
        
        if (myTasks.isEmpty()) {
            System.out.println("\n📋 No tasks assigned to you.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(55));
        System.out.println("        MY TASKS (" + myTasks.size() + " tasks)");
        System.out.println("=".repeat(55));
        
        for (Task task : myTasks) {
            System.out.println(task.displayTask());
        }
    }
    
    /**
     * Calculates total duration of all tasks
     * @return Total hours
     */
    public int getTotalTaskDuration() {
        int total = 0;
        for (Task task : tasks) {
            total += task.getTaskDuration();
        }
        return total;
    }
    
    /**
     * Calculates total duration of current user's tasks
     * @return Total hours for current user
     */
    public int getMyTotalDuration() {
        int total = 0;
        for (Task task : getMyTasks()) {
            total += task.getTaskDuration();
        }
        return total;
    }
    
    /**
     * Saves all tasks to a text file
     * Reference: Farrell, J. (2018). Chapter 13, pp. 700-730
     */
    public void saveTasksToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SAVE_FILE))) {
            for (Task task : tasks) {
                writer.println(task.toFileString());
            }
            System.out.println("✓ Tasks saved successfully to " + SAVE_FILE);
        } catch (IOException e) {
            System.out.println("✗ Error saving tasks: " + e.getMessage());
        }
    }
    
    /**
     * Loads tasks from a text file
     * Reference: Farrell, J. (2018). Chapter 13, pp. 700-730
     */
    public void loadTasksFromFile() {
        File file = new File(SAVE_FILE);
        if (!file.exists()) {
            return; // No saved file yet
        }
        
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty()) {
                    Task task = Task.fromFileString(line);
                    tasks.add(task);
                }
            }
            System.out.println("✓ Loaded " + tasks.size() + " tasks from " + SAVE_FILE);
        } catch (IOException e) {
            System.out.println("✗ Error loading tasks: " + e.getMessage());
        }
    }
    
    /**
     * Gets statistics about the task system
     * @return Formatted statistics string
     */
    public String getStatistics() {
        int pending = getTasksByStatus("Pending").size();
        int inProgress = getTasksByStatus("In Progress").size();
        int completed = getTasksByStatus("Completed").size();
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n┌─────────────────────────────────────────┐\n");
        sb.append("│              TASK STATISTICS            │\n");
        sb.append("├─────────────────────────────────────────┤\n");
        sb.append(String.format("│ Total Tasks:     %-29d│\n", tasks.size()));
        sb.append(String.format("│ Pending:         %-29d│\n", pending));
        sb.append(String.format("│ In Progress:     %-29d│\n", inProgress));
        sb.append(String.format("│ Completed:       %-29d│\n", completed));
        sb.append(String.format("│ Total Hours:     %-29d│\n", getTotalTaskDuration()));
        sb.append("└─────────────────────────────────────────┘");
        return sb.toString();
    }
}