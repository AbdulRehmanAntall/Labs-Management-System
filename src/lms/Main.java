package lms;

import lms.seed.SeedData;
import lms.storage.BinaryStore;
import lms.storage.Database;
import lms.model.*;

import java.io.Serializable;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Labs Management System: Seed, Save, Load, Display ===");

        // --- 1. Seed database ---
        SeedData.seedDatabase();

        // --- 2. Save each list from Database singleton ---
        Database db = Database.getInstance();
// --- 1. Save all lists ---
BinaryStore.save((Serializable) db.getBuildings(), "buildings.bin");
BinaryStore.save((Serializable) db.getRooms(), "rooms.bin");
BinaryStore.save((Serializable) db.getInstructors(), "instructors.bin");
BinaryStore.save((Serializable) db.getTas(), "tas.bin");
BinaryStore.save((Serializable) db.getCourses(), "courses.bin");
BinaryStore.save((Serializable) db.getSections(), "sections.bin");
BinaryStore.save((Serializable) db.getSessions(), "sessions.bin");
BinaryStore.save((Serializable) db.getAcademicOfficers(), "aos.bin");
BinaryStore.save((Serializable) db.getHods(), "hods.bin");
BinaryStore.save((Serializable) db.getSchedules(), "schedules.bin");
BinaryStore.save((Serializable) db.getTimeSheetEntries(), "timesheets.bin");
BinaryStore.save((Serializable) db.getCourses(), "lab_courses.bin"); // optional

System.out.println("\nAll data saved!");

// --- 2. Load each list back from files ---
List<Building> buildings = BinaryStore.load("buildings.bin");
List<Room> rooms = BinaryStore.load("rooms.bin");
List<Instructor> instructors = BinaryStore.load("instructors.bin");
List<TA> tas = BinaryStore.load("tas.bin");
List<Course> courses = BinaryStore.load("courses.bin");
List<Section> sections = BinaryStore.load("sections.bin");
List<Session> sessions = BinaryStore.load("sessions.bin");
List<AcademicOfficer> aos = BinaryStore.load("aos.bin");
List<HOD> hods = BinaryStore.load("hods.bin");
List<Schedule> schedules = BinaryStore.load("schedules.bin");
List<TimeSheetEntry> timesheets = BinaryStore.load("timesheets.bin");
List<Course> labCourses = BinaryStore.load("lab_courses.bin"); // optional

System.out.println("\n=== Loaded Data ===");

// --- 3. Display all lists ---
displayList("Buildings", buildings);
displayList("Rooms", rooms);
displayList("Instructors", instructors);
displayList("TAs", tas);
displayList("Courses", courses);
displayList("Sections", sections);
displayList("Sessions", sessions);
displayList("Academic Officers", aos);
displayList("HODs", hods);
displayList("Schedules", schedules);
displayList("TimeSheet Entries", timesheets);
displayList("Lab Courses", labCourses); // optional


        System.out.println("\n=== Done ===");
    }

    private static <T> void displayList(String title, List<T> list) {
        System.out.println("\n--- " + title + " ---");
        if (list == null || list.isEmpty()) {
            System.out.println("No data found.");
            return;
        }
        for (T item : list) {
            System.out.println(item);
        }
    }
}
