package storage;

import java.io.*;
import java.util.*;
import models.*;

public final class TaskStorage {

    // save task in users home folder
    private static final File DIR  = new File(System.getProperty("user.home"), ".primo_todo");
    private static final File FILE = new File(DIR, "tasks.txt");

    private TaskStorage() {} // prevent creating objects

    // save tasks to a text file
    public static void save(TaskManager manager) {
        try {
            if (!DIR.exists()) DIR.mkdirs(); // make folder if missing
            PrintWriter writer = new PrintWriter(new FileWriter(FILE));

            for (Task t : manager.getTasks()) {
                writer.println(
                    t.getTitle() + ";" +
                    t.getNotes() + ";" +
                    t.getPriority() + ";" +
                    t.getDueDate() + ";" +
                    t.isDone()
                );
            }

            writer.close();
        } catch (Exception e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // load all task from file
    public static void load(TaskManager manager) {
        manager.getTasks().clear(); // clear old data first

        if (!FILE.exists()) return; 

        try {
            Scanner sc = new Scanner(FILE);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(";");
                if (parts.length < 5) continue; // skip bad lines

                String title = parts[0];
                String notes = parts[1];
                Priority priority = Priority.valueOf(parts[2]);
                String dueDate = parts[3];
                boolean done = Boolean.parseBoolean(parts[4]);

                Task t = new Task(title, notes, priority, dueDate);
                t.setDone(done);
                manager.addTask(t);
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }
}
