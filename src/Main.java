import java.util.*;

class Task implements Comparable<Task> {
    int id;
    String title;
    String description;
    String priority; // High, Medium, Low
    String dueDate; // format "yyyy-mm-dd"
    boolean isCompleted;

    public Task(int id, String title, String description, String priority, String dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.isCompleted = false;
    }

    // Compare based on priority first, then by due date if priorities are the same
    @Override
    public int compareTo(Task other) {
        int priorityCompare = this.priority.compareTo(other.priority);
        if (priorityCompare == 0) {
            return this.dueDate.compareTo(other.dueDate); // Sort by due date if priority is the same
        }
        return priorityCompare;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Priority: " + priority + ", Due Date: " + dueDate + ", Status: " + (isCompleted ? "Completed" : "Pending");
    }
}

public class Main {
    static ArrayList<Task> tasks = new ArrayList<>();
    static PriorityQueue<Task> priorityQueue = new PriorityQueue<>();
    static HashMap<String, List<Task>> tasksByDate = new HashMap<>();
    static int taskIdCounter = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- To-Do List Management System ---");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. View Tasks by Priority");
            System.out.println("4. View Tasks by Due Date");
            System.out.println("5. Mark Task as Completed");
            System.out.println("6. Search Tasks by Title or Keyword");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addTask(sc);
                case 2 -> viewAllTasks();
                case 3 -> viewTasksByPriority();
                case 4 -> viewTasksByDueDate(sc);
                case 5 -> markTaskCompleted(sc);
                case 6 -> searchTask(sc);
                case 7 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    static void addTask(Scanner sc) {
        System.out.print("Enter task title: ");
        String title = sc.nextLine();
        System.out.print("Enter task description: ");
        String description = sc.nextLine();
        System.out.print("Enter task priority (High/Medium/Low): ");
        String priority = sc.nextLine();
        System.out.print("Enter task due date (yyyy-mm-dd): ");
        String dueDate = sc.nextLine();

        Task task = new Task(taskIdCounter++, title, description, priority, dueDate);
        tasks.add(task);
        priorityQueue.add(task);

        tasksByDate.computeIfAbsent(dueDate, k -> new ArrayList<>()).add(task); // Add task to due date list
        System.out.println("Task added successfully!");
    }

    static void viewAllTasks() {
        System.out.println("\n--- All Tasks ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    static void viewTasksByPriority() {
        System.out.println("\n--- Tasks by Priority ---");
        PriorityQueue<Task> tempQueue = new PriorityQueue<>(priorityQueue);
        while (!tempQueue.isEmpty()) {
            System.out.println(tempQueue.poll());
        }
    }

    static void viewTasksByDueDate(Scanner sc) {
        System.out.print("Enter due date (yyyy-mm-dd): ");
        String dueDate = sc.nextLine();
        List<Task> tasksOnDate = tasksByDate.get(dueDate);

        if (tasksOnDate == null || tasksOnDate.isEmpty()) {
            System.out.println("No tasks due on this date.");
        } else {
            System.out.println("\n--- Tasks due on " + dueDate + " ---");
            for (Task task : tasksOnDate) {
                System.out.println(task);
            }
        }
    }

    static void markTaskCompleted(Scanner sc) {
        System.out.print("Enter task ID to mark as completed: ");
        int id = sc.nextInt();
        for (Task task : tasks) {
            if (task.id == id) {
                task.isCompleted = true;
                priorityQueue.remove(task);
                System.out.println("Task marked as completed!");
                return;
            }
        }
        System.out.println("Task not found!");
    }

    static void searchTask(Scanner sc) {
        System.out.print("Enter a keyword to search: ");
        String keyword = sc.nextLine().toLowerCase();
        boolean found = false;

        for (Task task : tasks) {
            if (task.title.toLowerCase().contains(keyword) || task.description.toLowerCase().contains(keyword)) {
                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks found with the keyword: " + keyword);
        }
    }
}
