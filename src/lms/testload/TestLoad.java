package lms.testload;

import lms.model.*;
import lms.storage.BinaryStore;
import java.util.List;

public class TestLoad {
    
    public static void main(String[] args) {
        System.out.println("=== Loading and Verifying Serialized Data ===\n");
        
        // Load and display Instructors
        try {
            System.out.println("--- Instructors ---");
            List<Instructor> instructors = BinaryStore.loadInstructors("instructors.bin");
            if (instructors.isEmpty()) {
                System.out.println("No instructors found or file missing.");
            } else {
                System.out.println("Total instructors: " + instructors.size());
                for (Instructor instructor : instructors) {
                    System.out.println("  - " + instructor);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading instructors: " + e.getMessage());
        }
        
        // Load and display TAs
        try {
            System.out.println("\n--- Teaching Assistants (TAs) ---");
            List<TA> tas = BinaryStore.loadTAs("tas.bin");
            if (tas.isEmpty()) {
                System.out.println("No TAs found or file missing.");
            } else {
                System.out.println("Total TAs: " + tas.size());
                for (TA ta : tas) {
                    System.out.println("  - " + ta);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading TAs: " + e.getMessage());
        }
        
        // Load and display Buildings
        try {
            System.out.println("\n--- Buildings ---");
            List<Building> buildings = BinaryStore.loadBuildings("buildings.bin");
            if (buildings.isEmpty()) {
                System.out.println("No buildings found or file missing.");
            } else {
                System.out.println("Total buildings: " + buildings.size());
                for (Building building : buildings) {
                    System.out.println("  - ID: " + building.getBuildingId() + 
                                     ", Name: " + building.getName() + 
                                     ", Attendant: " + building.getAttendantName());
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading buildings: " + e.getMessage());
        }
        
        // Load and display Attendants
        try {
            System.out.println("\n--- Attendants ---");
            List<Attendant> attendants = BinaryStore.loadAttendants("attendants.bin");
            if (attendants.isEmpty()) {
                System.out.println("No attendants found or file missing.");
            } else {
                System.out.println("Total attendants: " + attendants.size());
                // Note: Attendant class doesn't have getters, so we can only show count
                for (int i = 0; i < attendants.size(); i++) {
                    System.out.println("  - Attendant #" + (i + 1));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading attendants: " + e.getMessage());
        }
        
        // Load and display Rooms
        try {
            System.out.println("\n--- Rooms ---");
            List<Room> rooms = BinaryStore.loadRooms("rooms.bin");
            if (rooms.isEmpty()) {
                System.out.println("No rooms found or file missing.");
            } else {
                System.out.println("Total rooms: " + rooms.size());
                for (Room room : rooms) {
                    System.out.println("  - ID: " + room.getRoomId() + 
                                     ", Number: " + room.getRoomNumber() + 
                                     ", Building: " + room.getBuilding().getName());
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading rooms: " + e.getMessage());
        }
        
        // Load and display Courses
        try {
            System.out.println("\n--- Courses ---");
            List<Course> courses = BinaryStore.loadCourses("courses.bin");
            if (courses.isEmpty()) {
                System.out.println("No courses found or file missing.");
            } else {
                System.out.println("Total courses: " + courses.size());
                for (Course course : courses) {
                    System.out.println("  - " + course);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading courses: " + e.getMessage());
        }
        
        // Load and display Sections
        try {
            System.out.println("\n--- Sections ---");
            List<Section> sections = BinaryStore.loadSections("sections.bin");
            if (sections.isEmpty()) {
                System.out.println("No sections found or file missing.");
            } else {
                System.out.println("Total sections: " + sections.size());
                for (Section section : sections) {
                    System.out.println("  - Section ID: " + section.getSectionId());
                    System.out.println("    Course: " + section.getCourse());
                    System.out.println("    Instructor: " + section.getInstructor());
                    System.out.println("    Room: " + section.getRoom());
                    System.out.println("    TAs: " + section.getTaList().size() + " assigned");
                    System.out.println("    Schedule: " + section.getWeeklySchedule());
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading sections: " + e.getMessage());
        }
        
        // Load and display TimeSheetEntries
        try {
            System.out.println("\n--- TimeSheet Entries ---");
            List<TimeSheetEntry> timeSheetEntries = BinaryStore.loadTimeSheetEntries("src/timesheets.bin");
            if (timeSheetEntries.isEmpty()) {
                System.out.println("No timesheet entries found or file missing.");
            } else {
                System.out.println("Total timesheet entries: " + timeSheetEntries.size());
                // Note: TimeSheetEntry class doesn't have getters, so we can only show count
                for (int i = 0; i < timeSheetEntries.size(); i++) {
                    System.out.println("  - TimeSheet Entry #" + (i + 1));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading timesheet entries: " + e.getMessage());
        }
        
        System.out.println("\n=== Data Loading Complete ===");
    }
}

