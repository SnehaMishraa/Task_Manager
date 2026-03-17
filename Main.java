import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        manager.loadTasks();

        while(true) {

            System.out.println("\n--- TASK MANAGER ---");
            System.out.println("1 Add Task");
            System.out.println("2 View Tasks");
            System.out.println("3 Delete Task");
            System.out.println("4 Mark Complete");
            System.out.println("5 Save Tasks");
            System.out.println("6 Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.print("Enter Task ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    manager.addTask(id, title);
                    break;

                case 2:
                    manager.viewTasks();
                    break;

                case 3:
                    System.out.print("Enter Task ID: ");
                    int deleteId = sc.nextInt();
                    manager.deleteTask(deleteId);
                    break;

                case 4:
                    System.out.print("Enter Task ID: ");
                    int completeId = sc.nextInt();
                    manager.markComplete(completeId);
                    break;

                case 5:
                    manager.saveTasks();
                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}