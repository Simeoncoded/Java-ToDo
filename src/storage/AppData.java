package storage;

import models.TaskManager;

public final class AppData {
    private static final TaskManager MANAGER = new TaskManager();
    private static boolean loaded = false;

    private AppData() {}

    public static TaskManager manager() {
        return MANAGER;
    }

    // load tasks from disk once per app launch
    public static void ensureLoaded() {
        if (!loaded) {
            TaskStorage.load(MANAGER);
            loaded = true;
        }
    }

    // save to disk 
    public static void save() {
        TaskStorage.save(MANAGER);
    }
}
