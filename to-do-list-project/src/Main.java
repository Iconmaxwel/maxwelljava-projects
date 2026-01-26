import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    String[] tasks = new String[20]; // stores tasks in memory
    int taskCount = 0;
    int choice;

    do {
      System.out.println("\n--- TODO LIST MENU ---");
      System.out.println("1. Add Tasks");
      System.out.println("2. View Tasks");
      System.out.println("3. Exit");
      System.out.print("Choose an option: ");

      while (!input.hasNextInt()) {
        System.out.print("Invalid input. Enter a number: ");
        input.next();
      }
      choice = input.nextInt();
      input.nextLine(); // clear buffer

      switch (choice) {

        case 1:
          int numberOfTasks;

          // Enforce minimum of 3 tasks
          do {
            System.out.print("How many tasks do you want to add? (minimum 3): ");
            while (!input.hasNextInt()) {
              System.out.print("Invalid input. Enter a number: ");
              input.next();
            }
            numberOfTasks = input.nextInt();
            input.nextLine(); // clear buffer
          } while (numberOfTasks < 3);

          for (int i = 0; i < numberOfTasks; i++) {
            if (taskCount < tasks.length) {
              System.out.print("Enter task " + (taskCount + 1) + ": ");
              tasks[taskCount] = input.nextLine();
              taskCount++;
            } else {
              System.out.println("Task list is full.");
              break;
            }
          }
          System.out.println("Tasks added successfully.");
          break;

        case 2:
          System.out.println("\n--- YOUR TASKS ---");
          if (taskCount == 0) {
            System.out.println("No tasks available.");
          } else {
            for (int i = 0; i < taskCount; i++) {
              System.out.println((i + 1) + ". " + tasks[i]);
            }
          }
          break;

        case 3:
          System.out.println("Exiting Todo List. Goodbye!");
          break;

        default:
          System.out.println("Invalid option. Try again.");
      }

    } while (choice != 3);

    input.close();
  }
}
