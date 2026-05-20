/*
 * PROG5121 POE - Part 2 Unit Tests
 * Student Name: [YOUR NAME]
 * Student Number: [YOUR NUMBER]
 */

public class TaskManagerTest {
    
    private static int testsPassed = 0;
    private static int testsFailed = 0;
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("        PART 2 - TASK MANAGER UNIT TESTS");
        System.out.println("=".repeat(60));
        
        testTaskCreation();
        testTaskValidation();
        testTaskStatusUpdate();
        testTaskManagerOperations();
        
        // Results
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                 TEST RESULTS");
        System.out.println("=".repeat(60));
        System.out.println("✓ Tests Passed: " + testsPassed);
        System.out.println("✗ Tests Failed: " + testsFailed);
        System.out.println("Total: " + (testsPassed + testsFailed) + " tests run");
        
        if (testsFailed == 0) {
            System.out.println("\n>>> ALL TESTS PASSED! <<<");
        }
    }
    
    private static void testTaskCreation() {
        System.out.println("\n--- Testing Task Creation ---");
        
        Task task = new Task("Test Task", "This is a test description", "user1", 5);
        
        // Test task properties
        assertTrue("Task ID is set", task.getTaskId() > 0);
        assertTrue("Task name is correct", task.getTaskName().equals("Test Task"));
        assertTrue("Task description is correct", task.getTaskDescription().equals("This is a test description"));
        assertTrue("Assigned user is correct", task.getAssignedUser().equals("user1"));
        assertTrue("Duration is correct", task.getTaskDuration() == 5);
        assertTrue("Initial status is Pending", task.getTaskStatus().equals("Pending"));
        assertTrue("Created date is set", task.getCreatedDate() != null);
    }
    
    private static void testTaskValidation() {
        System.out.println("\n--- Testing Task Validation ---");
        
        Task validTask = new Task("Valid", "Valid description here", "user1", 5);
        assertTrue("Valid task name passes", validTask.isValidTaskName());
        assertTrue("Valid description passes", validTask.isValidTaskDescription());
        assertTrue("Valid duration passes", validTask.isValidTaskDuration());
        
        Task invalidNameTask = new Task("No", "Valid description here", "user1", 5);
        assertTrue("Invalid name fails", !invalidNameTask.isValidTaskName());
        
        Task invalidDescTask = new Task("Valid", "Short", "user1", 5);
        assertTrue("Invalid description fails", !invalidDescTask.isValidTaskDescription());
        
        Task invalidDurationTask = new Task("Valid", "Valid description here", "user1", 0);
        assertTrue("Invalid duration fails", !invalidDurationTask.isValidTaskDuration());
    }
    
    private static void testTaskStatusUpdate() {
        System.out.println("\n--- Testing Task Status Update ---");
        
        Task task = new Task("Status Test", "Testing status updates", "user1", 3);
        
        assertTrue("Update to In Progress works", task.updateStatus("In Progress"));
        assertTrue("Status is In Progress", task.getTaskStatus().equals("In Progress"));
        
        assertTrue("Update to Completed works", task.updateStatus("Completed"));
        assertTrue("Status is Completed", task.getTaskStatus().equals("Completed"));
        
        assertTrue("Invalid status returns false", !task.updateStatus("Invalid"));
    }
    
    private static void testTaskManagerOperations() {
        System.out.println("\n--- Testing Task Manager Operations ---");
        
        TaskManager manager = new TaskManager("testuser");
        
        // Add tasks
        Task task1 = new Task("Task 1", "Description for task 1", "testuser", 2);
        Task task2 = new Task("Task 2", "Description for task 2", "otheruser", 3);
        Task task3 = new Task("Task 3", "Description for task 3", "testuser", 4);
        
        assertTrue("Add task 1 succeeds", manager.addTask(task1));
        assertTrue("Add task 2 succeeds", manager.addTask(task2));
        assertTrue("Add task 3 succeeds", manager.addTask(task3));
        
        // Test count
        assertTrue("Total tasks is 3", manager.getAllTasks().size() == 3);
        
        // Test find by ID
        Task foundTask = manager.findTaskById(task1.getTaskId());
        assertTrue("Find task by ID works", foundTask != null);
        assertTrue("Found task has correct name", foundTask.getTaskName().equals("Task 1"));
        
        // Test get my tasks
        assertTrue("My tasks count is 2", manager.getMyTasks().size() == 2);
        
        // Test get tasks by status
        assertTrue("Pending tasks count is 3", manager.getTasksByStatus("Pending").size() == 3);
        
        // Test update status
        assertTrue("Update status works", manager.updateTaskStatus(task1.getTaskId(), "In Progress"));
        assertTrue("Status updated correctly", manager.findTaskById(task1.getTaskId()).getTaskStatus().equals("In Progress"));
        
        // Test delete
        assertTrue("Delete task works", manager.deleteTask(task1.getTaskId()));
        assertTrue("Task count decreased", manager.getAllTasks().size() == 2);
        
        // Test total duration
        assertTrue("Total duration calculation works", manager.getTotalTaskDuration() == 7); // 3 + 4
        
        // Test my total duration
        assertTrue("My total duration calculation works", manager.getMyTotalDuration() == 4);
    }
    
    private static void assertTrue(String testName, boolean condition) {
        System.out.print("Testing: " + testName + "... ");
        if (condition) {
            System.out.println("PASSED");
            testsPassed++;
        } else {
            System.out.println("FAILED");
            testsFailed++;
        }
    }
}