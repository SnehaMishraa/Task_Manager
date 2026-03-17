import java.io.Serializable;

public class Task implements Serializable {

    private int id;
    private String title;
    private boolean completed;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public void markComplete() {
        completed = true;
    }

    public String toString() {
        return id + " | " + title + " | " + (completed ? "Completed" : "Pending");
    }
}