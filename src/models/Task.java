package models;

import java.util.UUID;

public class Task {
    private final String id;
    private String title;
    private String notes;
    private Priority priority;
    private String dueDate;
    private boolean done;

    // Constructor
    public Task(String title, String notes, Priority priority, String dueDate) {
        this.id = UUID.randomUUID().toString(); // generates unique ID
        this.title = title;
        this.notes = notes;
        this.priority = priority;
        this.dueDate = dueDate;
        this.done = false; // new tasks start as not done
    }

    // Getters and Setters 
    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public Priority getPriority() {
        return priority;
    }
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
    public String getDueDate() {
        return dueDate;
    }
    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
    public boolean isDone() {
        return done;
    }
    public void setDone(boolean done) {
        this.done = done;
    }

    //  Helper Method 
    public void toggleDone() {
        done = !done; // switches true, false
    }

    @Override
    public String toString() {
        return (done ? "[✓] " : "[ ] ") + title + " (Priority: " + priority + ")";
    }
}
