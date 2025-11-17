package lms.testload;

import lms.model.*;
import lms.storage.BinaryStore;
import java.util.List;

public class TestLoad {

    public static void main(String[] args) {
        System.out.println("=== Loading Serialized Data ===\n");

        loadAndPrint("Instructors", BinaryStore.load("instructors.bin"));
        loadAndPrint("TAs", BinaryStore.load("tas.bin"));
        loadAndPrint("Buildings", BinaryStore.load("buildings.bin"));
        loadAndPrint("Rooms", BinaryStore.load("rooms.bin"));
        loadAndPrint("Courses", BinaryStore.load("courses.bin"));
        loadAndPrint("Sections", BinaryStore.load("sections.bin"));
        loadAndPrint("TimeSheet Entries", BinaryStore.load("timesheets.bin"));

        System.out.println("\n=== Data Loading Complete ===");
    }

    private static <T> void loadAndPrint(String title, List<T> list) {
        System.out.println("--- " + title + " ---");
        if (list == null || list.isEmpty()) {
            System.out.println("No " + title.toLowerCase() + " found or file missing.\n");
            return;
        }
        System.out.println("Total " + title + ": " + list.size());
        for (T item : list) {
            System.out.println("  - " + item);
        }
        System.out.println();
    }
}
