package lms.seed;

import lms.model.*;
import lms.storage.BinaryStore;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SeedData {

    public static void initialize() {
        // Create Instructors
        Instructor i1 = new Instructor("I101", "Dr. Ahmed");
        Instructor i2 = new Instructor("I102", "Dr. Sara");
        List<Instructor> instructors = new ArrayList<>();
        instructors.add(i1);
        instructors.add(i2);

        // Create TAs
        TA t1 = new TA("T201", "Ali");
        TA t2 = new TA("T202", "Zoya");
        List<TA> tas = new ArrayList<>();
        tas.add(t1);
        tas.add(t2);

        // Create Building
        Building b1 = new Building("B1", "Main Building", "Attendant1");
        List<Building> buildings = new ArrayList<>();
        buildings.add(b1);

        // Create Attendant
        Attendant attendant1 = new Attendant("A1", "Attendant1", b1);
        List<Attendant> attendants = new ArrayList<>();
        attendants.add(attendant1);

        // Create Rooms
        Room r1 = new Room("R1", "101", b1);
        Room r2 = new Room("R2", "102", b1);
        List<Room> rooms = new ArrayList<>();
        rooms.add(r1);
        rooms.add(r2);

        // Create Lab Course
        Course labCourse = new Course("CS200", "Data Structures Lab");
        List<Course> courses = new ArrayList<>();
        courses.add(labCourse);

        // Create Schedules for Sections
        // Section 1: Monday 9:00 AM - 11:00 AM
        Schedule schedule1 = new Schedule(
            LocalDateTime.of(2025, 1, 6, 9, 0),  // Monday, Jan 6, 2025 at 9:00 AM
            LocalDateTime.of(2025, 1, 6, 11, 0)  // Monday, Jan 6, 2025 at 11:00 AM
        );

        // Section 2: Wednesday 2:00 PM - 4:00 PM
        Schedule schedule2 = new Schedule(
            LocalDateTime.of(2025, 1, 8, 14, 0),  // Wednesday, Jan 8, 2025 at 2:00 PM
            LocalDateTime.of(2025, 1, 8, 16, 0)   // Wednesday, Jan 8, 2025 at 4:00 PM
        );

        // Create Sections
        List<TA> section1TAs = new ArrayList<>();
        section1TAs.add(t1);
        section1TAs.add(t2);

        List<TA> section2TAs = new ArrayList<>();
        section2TAs.add(t1);

        Section section1 = new Section("S1", labCourse, i1, section1TAs, r1, schedule1);
        Section section2 = new Section("S2", labCourse, i2, section2TAs, r2, schedule2);

        List<Section> sections = new ArrayList<>();
        sections.add(section1);
        sections.add(section2);

        // Create TimeSheetEntry for section1
        TimeSheetEntry entry1 = new TimeSheetEntry(
            LocalDateTime.of(2025, 1, 6, 9, 0),
            LocalDateTime.of(2025, 1, 6, 11, 0)
        );
        TimeSheetEntry entry2 = new TimeSheetEntry(
            LocalDateTime.of(2025, 1, 13, 9, 0),
            LocalDateTime.of(2025, 1, 13, 11, 0)
        );
        List<TimeSheetEntry> timeSheetEntries = new ArrayList<>();
        timeSheetEntries.add(entry1);
        timeSheetEntries.add(entry2);

        // Save all data using BinaryStore
        BinaryStore.saveInstructors(instructors, "instructors.bin");
        BinaryStore.saveTAs(tas, "tas.bin");
        BinaryStore.saveBuildings(buildings, "buildings.bin");
        BinaryStore.saveAttendants(attendants, "attendants.bin");
        BinaryStore.saveRooms(rooms, "rooms.bin");
        BinaryStore.saveCourses(courses, "courses.bin");
        BinaryStore.saveSections(sections, "sections.bin");
        BinaryStore.saveTimeSheetEntries(timeSheetEntries, "timesheets.bin");

        System.out.println("Seed data generated and saved successfully.");
    }
}

