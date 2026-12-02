public class Task {

    int taskId;
    String taskName;
    String subject;
    String deadline;
    String priority;
    boolean completed;

    Task(int taskId, String taskName, String subject,
         String deadline, String priority) {

        this.taskId = taskId;
        this.taskName = taskName;
        this.subject = subject;
        this.deadline = deadline;
        this.priority = priority;
        this.completed = false;
    }

    void markCompleted() {
        completed = true;
    }

    void displayTask() {

        System.out.println("Task ID: " + taskId);
        System.out.println("Task: " + taskName);
        System.out.println("Subject: " + subject);
        System.out.println("Deadline: " + deadline);
        System.out.println("Priority: " + priority);

        if (completed) {
            System.out.println("Status: Completed");
        } else {
            System.out.println("Status: Pending");
        }
    }
}