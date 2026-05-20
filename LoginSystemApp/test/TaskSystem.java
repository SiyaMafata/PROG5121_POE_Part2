/*
 * Reference: Farrell, J. (2018). Java Programming. 10th ed.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class TaskSystem {
    
    private static Scanner scanner = new Scanner(System.in);
    private static Login loginSystem;
    private static TaskManager taskManager;
    private static String loggedInUser;
    private static boolean isLoggedIn = false;
    
    public static void main(String[] args) {
        displayWelcomeBanner();
        
        // Initialize login system
        loginSystem = new Login();
        
        // Main program loop
        boolean running = true;
        while (running) {
            if (!isLoggedIn) {
                // Show login/register menu
                showAuthMenu();
            } else {
                // Show main task management menu
                showMainMenu();
            }
            
            // Option to exit
            System.out.print("\nDo you want to exit the program? (yes/no): ");
            String exitChoice = scanner.nextLine().toLowerCase();
            if (exitChoice.equals("yes") || exitChoice.equals("y")) {
                running = false;
                System.out.println("\nThank you for using TaskMaster!");
                System.out.println("Goodbye!");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the authentication menu (Register/Login)
     */
    private static void showAuthMenu() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("            TASKMASTER - AUTHENTICATION");
        System.out.println("=".repeat(55));
        System.out.println("1. Register New Account");
        System.out.println("2. Login to Existing Account");
        System.out.println("3. Exit");
        System.out.print("\nEnter your choice (1-3): ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                registerNewUser();
                break;
            case 2:
                loginExistingUser();
                break;
            case 3:
                System.out.println("Exiting...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
    
    /**
     * Handles new user registration
     */
    private static void registerNewUser() {
        System.out.println("\n--- REGISTRATION ---");
        
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        
        // Get valid username
        String username = getValidUsername();
        
        // Get valid password
        String password = getValidPassword();
        
        // Get valid phone number
        String phoneNumber = getValidPhoneNumber();
        
        // Register the user
        String result = loginSystem.registerUser(username, password, phoneNumber, 
                                                  firstName, lastName);
        System.out.println("\n" + result);
        
        if (result.equals("User successfully registered!")) {
            System.out.println("You can now login with your credentials.");
        }
    }
    
    /**
     * Handles user login
     */
    private static void loginExistingUser() {
        System.out.println("\n--- LOGIN ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        String status = loginSystem.returnLoginStatus(username, password);
        System.out.println(status);
        
        if (status.contains("Welcome")) {
            isLoggedIn = true;
            loggedInUser = username;
            // Initialize TaskManager for this user
            taskManager = new TaskManager(loggedInUser);
            System.out.println("\n✓ Login successful! Welcome to TaskMaster.");
        }
    }
    
    /**
     * Displays the main task management menu
     */
    private static void showMainMenu() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("              TASKMASTER - MAIN MENU");
        System.out.println("=".repeat(55));
        System.out.println("Logged in as: " + loggedInUser);
        System.out.println("-".repeat(55));
        System.out.println("1. Create New Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. View My Tasks");
        System.out.println("4. View Tasks by Status");
        System.out.println("5. Update Task Status");
        System.out.println("6. Delete Task");
        System.out.println("7. View Statistics");
        System.out.println("8. Logout");
        System.out.print("\nEnter your choice (1-8): ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                createNewTask();
                break;
            case 2:
                taskManager.displayAllTasks();
                break;
            case 3:
                taskManager.displayMyTasks();
                break;
            case 4:
                viewTasksByStatus();
                break;
            case 5:
                updateTaskStatus();
                break;
            case 6:
                deleteTask();
                break;
            case 7:
                showStatistics();
                break;
            case 8:
                logout();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
        
        // Pause before returning to menu
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    /**
     * Creates a new task with user input
     */
    private static void createNewTask() {
        System.out.println("\n--- CREATE NEW TASK ---");
        
        // Get task name
        String taskName = "";
        while (taskName.length() < 3) {
            System.out.print("Task Name (minimum 3 characters): ");
            taskName = scanner.nextLine();
            if (taskName.length() < 3) {
                System.out.println("Task name must be at least 3 characters.");
            }
        }
        
        // Get task description
        String taskDescription = "";
        while (taskDescription.length() < 10) {
            System.out.print("Task Description (minimum 10 characters): ");
            taskDescription = scanner.nextLine();
            if (taskDescription.length() < 10) {
                System.out.println("Description must be at least 10 characters.");
            }
        }
        
        // Get assigned user
        System.out.print("Assign to username (leave blank for yourself): ");
        String assignedTo = scanner.nextLine();
        if (assignedTo.trim().isEmpty()) {
            assignedTo = loggedInUser;
        }
        
        // Get task duration
        int duration = 0;
        while (duration <= 0) {
            System.out.print("Estimated duration (hours, must be > 0): ");
            duration = getIntInput();
            if (duration <= 0) {
                System.out.println("Duration must be a positive number.");
            }
        }
        
        // Create and add task
        Task newTask = new Task(taskName, taskDescription, assignedTo, duration);
        
        if (taskManager.addTask(newTask)) {
            System.out.println("\n✓ Task created successfully!");
            System.out.println(newTask.displayTask());
        } else {
            System.out.println("\n✗ Failed to create task. Please check your inputs.");
        }
    }
    
    /**
     * Views tasks filtered by status
     */
    private static void viewTasksByStatus() {
        System.out.println("\n--- VIEW TASKS BY STATUS ---");
        System.out.println("1. Pending");
        System.out.println("2. In Progress");
        System.out.println("3. Completed");
        System.out.print("Select status (1-3): ");
        
        int choice = getIntInput();
        String status = "";
        
        switch (choice) {
            case 1:
                status = "Pending";
                break;
            case 2:
                status = "In Progress";
                break;
            case 3:
                status = "Completed";
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        
        ArrayList<Task> filteredTasks = taskManager.getTasksByStatus(status);
        
        if (filteredTasks.isEmpty()) {
            System.out.println("\nNo tasks with status: " + status);
        } else {
            System.out.println("\n=== TASKS: " + status + " (" + filteredTasks.size() + ") ===");
            for (Task task : filteredTasks) {
                System.out.println(task.displayTask());
            }
        }
    }
    
    /**
     * Updates the status of an existing task
     */
    private static void updateTaskStatus() {
        System.out.println("\n--- UPDATE TASK STATUS ---");
        taskManager.displayMyTasks();
        
        System.out.print("\nEnter Task ID to update: ");
        int taskId = getIntInput();
        
        Task task = taskManager.findTaskById(taskId);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }
        
        System.out.println("\nCurrent Status: " + task.getTaskStatus());
        System.out.println("1. Pending");
        System.out.println("2. In Progress");
        System.out.println("3. Completed");
        System.out.print("Select new status (1-3): ");
        
        int choice = getIntInput();
        String newStatus = "";
        
        switch (choice) {
            case 1:
                newStatus = "Pending";
                break;
            case 2:
                newStatus = "In Progress";
                break;
            case 3:
                newStatus = "Completed";
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        
        if (taskManager.updateTaskStatus(taskId, newStatus)) {
            System.out.println("✓ Task status updated successfully!");
        } else {
            System.out.println("✗ Failed to update task status.");
        }
    }
    
    /**
     * Deletes a task
     */
    private static void deleteTask() {
        System.out.println("\n--- DELETE TASK ---");
        taskManager.displayMyTasks();
        
        System.out.print("\nEnter Task ID to delete: ");
        int taskId = getIntInput();
        
        Task task = taskManager.findTaskById(taskId);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }
        
        System.out.println("\nTask to delete:");
        System.out.println(task.displayTask());
        System.out.print("\nAre you sure you want to delete this task? (yes/no): ");
        String confirm = scanner.nextLine().toLowerCase();
        
        if (confirm.equals("yes") || confirm.equals("y")) {
            if (taskManager.deleteTask(taskId)) {
                System.out.println("✓ Task deleted successfully!");
            } else {
                System.out.println("✗ Failed to delete task.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    /**
     * Displays statistics about tasks
     */
    private static void showStatistics() {
        System.out.println(taskManager.getStatistics());
        System.out.println("\n📊 Your Personal Stats:");
        System.out.println("   Tasks assigned to you: " + taskManager.getMyTasks().size());
        System.out.println("   Total hours for you: " + taskManager.getMyTotalDuration());
    }
    
    /**
     * Logs out the current user
     */
    private static void logout() {
        System.out.println("\n--- LOGOUT ---");
        System.out.print("Are you sure you want to logout? (yes/no): ");
        String confirm = scanner.nextLine().toLowerCase();
        
        if (confirm.equals("yes") || confirm.equals("y")) {
            isLoggedIn = false;
            loggedInUser = null;
            taskManager = null;
            System.out.println("✓ You have been logged out successfully.");
        } else {
            System.out.println("Logout cancelled.");
        }
    }
    
    // ==================== HELPER METHODS ====================
    
    private static void displayWelcomeBanner() {
        System.out.println("\n" + "*".repeat(60));
        System.out.println("*" + " ".repeat(58) + "*");
        System.out.println("*" + centerText("WELCOME TO TASKMASTER", 58) + "*");
        System.out.println("*" + centerText("Task Management System", 58) + "*");
        System.out.println("*" + " ".repeat(58) + "*");
        System.out.println("*" + centerText("PROG5121 POE - Part 2", 58) + "*");
        System.out.println("*" + " ".repeat(58) + "*");
        System.out.println("*".repeat(60));
    }
    
    private static String centerText(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }
        int leftPadding = (width - text.length()) / 2;
        int rightPadding = width - text.length() - leftPadding;
        return " ".repeat(leftPadding) + text + " ".repeat(rightPadding);
    }
    
    private static int getIntInput() {
        while (true) {
            try {
                int input = Integer.parseInt(scanner.nextLine());
                return input;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    
    private static String getValidUsername() {
        String username;
        boolean isValid = false;
        
        do {
            System.out.print("Enter Username (contains '_' and ≤ 5 chars): ");
            username = scanner.nextLine();
            if (loginSystem.checkUserName(username)) {
                isValid = true;
                System.out.println("✓ Username successfully captured.");
            } else {
                System.out.println("✗ Username is not correctly formatted; please ensure that your username " +
                                 "contains an underscore and is no longer than five characters.");
            }
        } while (!isValid);
        
        return username;
    }
    
    private static String getValidPassword() {
        String password;
        boolean isValid = false;
        
        do {
            System.out.print("Enter Password (8+ chars, capital, number, special): ");
            password = scanner.nextLine();
            if (loginSystem.checkPasswordComplexity(password)) {
                isValid = true;
                System.out.println("✓ Password successfully captured.");
            } else {
                System.out.println("✗ Password is not correctly formatted; please ensure that the password " +
                                 "contains at least eight characters, a capital letter, a number, and a special character.");
            }
        } while (!isValid);
        
        return password;
    }
    
    private static String getValidPhoneNumber() {
        String phoneNumber;
        boolean isValid = false;
        
        do {
            System.out.print("Enter Cell Phone Number (+27XXXXXXXXX): ");
            phoneNumber = scanner.nextLine();
            if (loginSystem.checkCellPhoneNumber(phoneNumber)) {
                isValid = true;
                System.out.println("✓ Cell phone number successfully added.");
            } else {
                System.out.println("✗ Cell phone number incorrectly formatted or does not contain international code.");
            }
        } while (!isValid);
        
        return phoneNumber;
    }
}