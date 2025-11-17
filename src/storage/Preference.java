package storage;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public final class Preference {

    private static final File DIR  = new File(System.getProperty("user.home"), ".primo_todo");
    private static final File FILE = new File(DIR, "privacy.txt");

    private Preference() {}

    // returns true if the file exists and contains ACCEPTED
    public static boolean isPrivacyAccepted() {
        try {
            if (!FILE.exists()) return false;
            try (Scanner sc = new Scanner(FILE, "UTF-8")) {
                String s = sc.hasNextLine() ? sc.nextLine().trim() : "";
                return "ACCEPTED".equalsIgnoreCase(s);
            }
        } catch (Exception e) {
            return false; //if anything goes wrong return false
        }
    }

    // writes either ACCEPTED or DECLINED to the file
    public static void setPrivacyAccepted(boolean accepted) {
        try {
            if (!DIR.exists()) DIR.mkdirs();
            try (FileWriter fw = new FileWriter(FILE, false)) {
                fw.write(accepted ? "ACCEPTED" : "DECLINED");
            }
        } catch (Exception ignored) { }
    }
}
