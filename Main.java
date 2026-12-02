import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Task> tasks = new ArrayList<>();

        int taskId = 1;

        // Load saved tasks when the program starts
        try {
            File file = new File("tasks.txt");

            if (file.exists()) {

                Scanner fileReader = new Scanner(file);

                while (fileReader.hasNextLine()) {

                    String line = fileReader.nextLine();
                    String[] data = line.split("\\|", -1);

                    if (data.length == 6) {

                        int id = Integer.parseInt(data[0]);

                        Task task = new Task(
                            id,
                            data[1],
                            data[2],
                            data[3],
                            data[4]
                        );

                        if (data[5].equals("true")) {
                            task.markCompleted();
                        }

                        tasks.add(task);

                        if (id >= taskId) {
                            taskId = id + 1;
                        }
                    }
                }

                fileReader.close();
            }

        } catch (Exception e) {
            System.out.println("Error loading saved tasks.");
        }

        while (true) {

            System.out.println("\n================================");
            System.out.println("      STUDENT TASK MANAGER");
            System.out.println("================================");

            System.out.println("1. Add a New Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete a Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            // Add a new task
            if (choice == 1) {

                System.out.print("Enter task name: ");
                String taskName = sc.nextLine();

                System.out.print("Enter subject: ");
                String subject = sc.nextLine();

                System.out.print("Enter deadline (DD-MM-YYYY): ");
                String deadline = sc.nextLine();

                System.out.print("Enter priority (High/Medium/Low): ");
                String priority = sc.nextLine();

                Task task = new Task(
                    taskId, taskName, subject, deadline, priority
                );

                tasks.add(task);
                taskId++;

                saveTasks(tasks);

                System.out.println("Task added successfully!");
            }

            // View all tasks
            else if (choice == 2) {

                if (tasks.isEmpty()) {
                    System.out.println("No tasks available.");
                } else {
                    for (Task task : tasks) {
                        task.displayTask();
                        System.out.println("------------------------");
                    }
                }
            }

            // Mark task as completed
            else if (choice == 3) {

                System.out.print("Enter Task ID to mark as completed: ");
                int id = sc.nextInt();

                boolean found = false;

                for (Task task : tasks) {

                    if (task.taskId == id) {

                        task.markCompleted();
                        found = true;

                        System.out.println("Task marked as completed!");
                        break;
                    }
                }

                if (found) {
                    saveTasks(tasks);
                } else {
                    System.out.println("Task ID not found.");
                }
            }

            // Delete a task
            else if (choice == 4) {

                System.out.print("Enter Task ID to delete: ");
                int id = sc.nextInt();

                boolean found = false;

                for (int i = 0; i < tasks.size(); i++) {

                    if (tasks.get(i).taskId == id) {

                        tasks.remove(i);
                        found = true;

                        System.out.println("Task deleted successfully!");
                        break;
                    }
                }

                if (found) {
                    saveTasks(tasks);
                } else {
                    System.out.println("Task ID not found.");
                }
            }

            // Exit
            else if (choice == 5) {

                System.out.println("Exiting Student Task Manager.");
                break;
            }

            else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    // Save tasks to a text file
    static void saveTasks(ArrayList<Task> tasks) {

        try {

            FileWriter writer = new FileWriter("tasks.txt");

            for (Task task : tasks) {

                writer.write(
                    task.taskId + "|" +
                    task.taskName + "|" +
                    task.subject + "|" +
                    task.deadline + "|" +
                    task.priority + "|" +
                    task.completed + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving tasks.");
        }
    }
}