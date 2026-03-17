import java.util.*;
import java.io.*;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();
    private final String FILE = "tasks.dat";

    public void addTask(int id, String title) {
        Task t = new Task(id, title);
        tasks.add(t);
        System.out.println("Task Added!");
    }

    public void viewTasks() {

        if(tasks.isEmpty()) {
            System.out.println("No tasks available");
            return;
        }

        for(Task t : tasks) {
            System.out.println(t);
        }
    }

    public void deleteTask(int id) {

        Iterator<Task> it = tasks.iterator();

        while(it.hasNext()) {
            Task t = it.next();

            if(t.getId() == id) {
                it.remove();
                System.out.println("Task Deleted");
                return;
            }
        }

        System.out.println("Task not found");
    }

    public void markComplete(int id) {

        for(Task t : tasks) {

            if(t.getId() == id) {
                t.markComplete();
                System.out.println("Task Completed");
                return;
            }
        }

        System.out.println("Task not found");
    }

    public void saveTasks() {

        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(FILE));

            out.writeObject(tasks);
            out.close();

            System.out.println("Tasks Saved!");

        } catch(Exception e) {
            System.out.println("Error Saving");
        }
    }

    public void loadTasks() {

        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(FILE));

            tasks = (ArrayList<Task>) in.readObject();
            in.close();

        } catch(Exception e) {
            System.out.println("No previous tasks found");
        }
    }
}