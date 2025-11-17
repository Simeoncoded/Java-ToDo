package models;

import java.util.ArrayList;

public class TaskManager {

    // list to store task objects
    private ArrayList<Task> tasks;

    public TaskManager() {
        this.tasks = new ArrayList<Task>();
        loadDummyTasks();  
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    // method to add a new task
    public void addTask(Task task) {
        tasks.add(task);
    }


    public void showAllTasks() {
        for (Task t : tasks) {
            System.out.println(t);
        }
    }

  
    public void loadDummyTasks() {
        tasks.add(new Task("Buy milk", "2L whole milk", Priority.LOW, "2025-10-30"));
        tasks.add(new Task("Finish Java project", "UI + file save", Priority.HIGH, "2025-11-01"));
        tasks.add(new Task("Email professor", "Ask about rubric", Priority.MEDIUM, "2025-10-28"));
        tasks.add(new Task("Gym session", "Leg day", Priority.LOW, ""));
        tasks.add(new Task("Pay phone bill", "Use online banking", Priority.MEDIUM, "2025-10-27"));
    }
}
