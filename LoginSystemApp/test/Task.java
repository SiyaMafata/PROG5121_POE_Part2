/*
 * Reference: Farrell, J. (2018). Java Programming. 10th ed. Chapter 8 (Arrays)
 */

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    
    // Instance variables
    private int taskId;
    private String taskName;
    private String taskDescription;
    private String taskStatus; // "Pending", "In Progress", "Completed"
    private LocalDateTime createdDate;
    private String assignedUser; // Username of person assigned to task
    private int taskDuration; // Estimated duration in hours
    
    // Static counter for auto-generating task IDs
    private static int nextTaskId = 1;
    
    // Date formatter for display
    private static final DateTimeFormatter DATE_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    /**
     * Constructor for creating a new task
     * @param taskName - Name/title of the task
     * @param taskDescription - Detailed description
     * @param assignedUser - Username assigned to task
     * @param taskDuration - Estimated duration in hours
     */
    public Task(String taskName, String taskDescription, 
                String assignedUser, int taskDuration) {
        this.taskId = nextTaskId++;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.taskStatus = "Pending";
        this.createdDate = LocalDateTime.now();
        this.assignedUser = assignedUser;
        this.taskDuration = taskDuration;
    }
    
    /**
     * Validates that task name is at least 3 characters long
     * @return true if valid, false otherwise
     */
    public boolean isValidTaskName() {
        return taskName != null && taskName.length() >= 3;
    }
    
    /**
     * Validates that task description is at least 10 characters long
     * @return true if valid, false otherwise
     */
    public boolean isValidTaskDescription() {
        return taskDescription != null && taskDescription.length() >= 10;
    }
    
    /**
     * Validates that task duration is positive (greater than 0)
     * @return true if valid, false otherwise
     */
    public boolean isValidTaskDuration() {
        return taskDuration > 0;
    }
    
    /**
     * Updates the task status
     * @param newStatus - New status (must be valid)
     * @return true if status was updated, false if invalid
     */
    public boolean updateStatus(String newStatus) {
        // Valid status values
        if (newStatus.equals("Pending") || 
            newStatus.equals("In Progress") || 
            newStatus.equals("Completed")) {
            this.taskStatus = newStatus;
            return true;
        }
        return false;
    }
    
    /**
     * Displays task information in a formatted way
     * @return Formatted task string
     */
    public String displayTask() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n┌─────────────────────────────────────────┐\n");
        sb.append(String.format("│ Task ID:     %-30d│\n", taskId));
        sb.append(String.format("│ Task Name:   %-30s│\n", taskName));
        sb.append(String.format("│ Status:      %-30s│\n", taskStatus));
        sb.append(String.format("│ Assigned To: %-30s│\n", assignedUser));
        sb.append(String.format("│ Duration:    %-30d hours│\n", taskDuration));
        sb.append(String.format("│ Created:     %-30s│\n", 
                  createdDate.format(DATE_FORMATTER)));
        sb.append("├─────────────────────────────────────────┤\n");
        
        // Wrap description text (max 40 characters per line)
        String desc = taskDescription;
        int maxLineLength = 38;
        sb.append("│ Description:                              │\n");
        for (int i = 0; i < desc.length(); i += maxLineLength) {
            int end = Math.min(i + maxLineLength, desc.length());
            sb.append(String.format("│   %-40s│\n", desc.substring(i, end)));
        }
        sb.append("└─────────────────────────────────────────┘");
        
        return sb.toString();
    }
    
    /**
     * Returns a comma-separated string for file storage
     * @return CSV formatted string
     */
    public String toFileString() {
        return taskId + "," + taskName + "," + taskDescription + "," + 
               taskStatus + "," + createdDate + "," + assignedUser + "," + 
               taskDuration;
    }
    
    /**
     * Creates a Task object from a CSV string
     * @param csvLine - CSV formatted string
     * @return Task object
     */
    public static Task fromFileString(String csvLine) {
        String[] parts = csvLine.split(",");
        Task task = new Task(parts[1], parts[2], parts[5], Integer.parseInt(parts[6]));
        task.taskId = Integer.parseInt(parts[0]);
        task.taskStatus = parts[3];
        task.createdDate = LocalDateTime.parse(parts[4]);
        
        // Update the static counter to avoid ID conflicts
        if (task.taskId >= nextTaskId) {
            nextTaskId = task.taskId + 1;
        }
        return task;
    }
    
    // ==================== GETTER METHODS ====================
    
    public int getTaskId() {
        return taskId;
    }
    
    public String getTaskName() {
        return taskName;
    }
    
    public String getTaskDescription() {
        return taskDescription;
    }
    
    public String getTaskStatus() {
        return taskStatus;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    
    public String getAssignedUser() {
        return assignedUser;
    }
    
    public int getTaskDuration() {
        return taskDuration;
    }
    
    public static int getNextTaskId() {
        return nextTaskId;
    }
    
    // ==================== SETTER METHODS ====================
    
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }
    
    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }
    
    public void setAssignedUser(String assignedUser) {
        this.assignedUser = assignedUser;
    }
    
    public void setTaskDuration(int taskDuration) {
        this.taskDuration = taskDuration;
    }
}