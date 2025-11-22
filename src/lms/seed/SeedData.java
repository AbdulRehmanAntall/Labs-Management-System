package lms.seed;

import lms.model.*;
import lms.model.TimeSheetEntry.EntryStatus;
import lms.storage.Database;

import java.security.KeyStore.Entry;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SeedData {

    public static void seedDatabase(Database db) {
        List<Building> buildings = seedBuildings();
        db.setBuildings(buildings);

        List<Room> rooms = seedRooms(buildings);
        db.setRooms(rooms);

        List<Instructor> instructors = seedInstructors();
        db.setInstructors(instructors);

        List<TA> tas = seedTAs();
        db.setTas(tas);

        db.setAcademicOfficers(seedAOs());
        db.setHods(seedHODs());
        db.setCourses(seedCourses());

        List<Schedule> schedules = seedSchedules();
        db.setSchedules(schedules);

        List<Section> sections = seedSections(db.getCourses(), instructors, tas, rooms, schedules);
        db.setSections(sections);

        List<Session> sessions = seedSessions(sections);
        db.setSessions(sessions);

        List<TimeSheetEntry> timeSheets = seedTimeSheetEntries(sections);
        db.setTimeSheetEntries(timeSheets);

        System.out.println("Database seeding completed!");
    }

    // -------------------- Buildings and Rooms --------------------
    public static List<Building> seedBuildings() {
        Building b1 = new Building("b1", "Engineering Block", "John Doe");
        Building b2 = new Building("b2", "Science Block", "Jane Smith");
        return Arrays.asList(b1, b2);
    }

    public static List<Room> seedRooms(List<Building> buildings) {
        Room r1 = new Room("r1", "101", buildings.get(0));
        Room r2 = new Room("r2", "102", buildings.get(0));
        Room r3 = new Room("r3", "201", buildings.get(1));
        Room r4 = new Room("r4", "202", buildings.get(1));

        buildings.get(0).setRooms(Arrays.asList(r1, r2));
        buildings.get(1).setRooms(Arrays.asList(r3, r4));

        return Arrays.asList(r1, r2, r3, r4);
    }

    // -------------------- Instructors and TAs --------------------
    public static List<Instructor> seedInstructors() {
        Instructor ins1 = new Instructor("i1", "Dr. Smith");
        Instructor ins2 = new Instructor("i2", "Dr. Johnson");
        Instructor ins3 = new Instructor("i3", "Dr. Patel");
        return Arrays.asList(ins1, ins2, ins3);
    }

    public static List<TA> seedTAs() {
        TA ta1 = new TA("ta1", "Alice");
        TA ta2 = new TA("ta2", "Bob");
        TA ta3 = new TA("ta3", "Charlie");
        TA ta4 = new TA("ta4", "Diana");
        TA ta5 = new TA("ta5", "Eve");
        return Arrays.asList(ta1, ta2, ta3, ta4, ta5);
    }

    // -------------------- Academic Officers & HODs --------------------
    public static List<AcademicOfficer> seedAOs() {
        return List.of(new AcademicOfficer("Mr. Admin"));
    }

    public static List<HOD> seedHODs() {
        return List.of(new HOD("Dr. Head"));
    }

    // -------------------- Courses --------------------
    public static List<Course> seedCourses() {
        Course c1 = new Course("CS101", "Intro to CS");
        Course c2 = new Course("CS102", "Data Structures");
        Course c3 = new Course("CS103", "Algorithms");
        Course c4 = new Course("CS104", "Computer Networks");
        return Arrays.asList(c1, c2, c3, c4);
    }

    // -------------------- Schedules --------------------
    public static List<Schedule> seedSchedules() {
        Schedule sched1 = new Schedule(LocalDateTime.of(2025,11,17,10,0), LocalDateTime.of(2025,11,17,12,0));
        Schedule sched2 = new Schedule(LocalDateTime.of(2025,11,17,13,0), LocalDateTime.of(2025,11,17,15,0));
        Schedule sched3 = new Schedule(LocalDateTime.of(2025,11,18,9,0), LocalDateTime.of(2025,11,18,11,0));
        Schedule sched4 = new Schedule(LocalDateTime.of(2025,11,18,12,0), LocalDateTime.of(2025,11,18,14,0));
        return Arrays.asList(sched1, sched2, sched3, sched4);
    }

    // -------------------- Sections --------------------
    public static List<Section> seedSections(List<Course> courses, List<Instructor> instructors, List<TA> tas,
                                             List<Room> rooms, List<Schedule> schedules) {
        Section sec1 = new Section("S1", courses.get(0), instructors.get(0),
                                   Arrays.asList(tas.get(0), tas.get(1)), rooms.get(0), schedules.get(0));
        Section sec2 = new Section("S2", courses.get(1), instructors.get(1),
                                   Arrays.asList(tas.get(2)), rooms.get(1), schedules.get(1));
        Section sec3 = new Section("S3", courses.get(2), instructors.get(0),
                                   Arrays.asList(tas.get(1), tas.get(3)), rooms.get(2), schedules.get(2));
        Section sec4 = new Section("S4", courses.get(3), instructors.get(2),
                                   Arrays.asList(tas.get(4)), rooms.get(3), schedules.get(3));
        return Arrays.asList(sec1, sec2, sec3, sec4);
    }

    // -------------------- Sessions --------------------
    public static List<Session> seedSessions(List<Section> sections) {
        List<Session> sessions = new ArrayList<>();
        Session sess1 = new Session("sess1", 1, LocalDateTime.of(2025,11,17,10,0,0), LocalDateTime.of(2025,11,17,12,0,0), false);
        Session sess2 = new Session("sess2", 1, LocalDateTime.of(2025,11,17,13,0,0), LocalDateTime.of(2025,11,17,15,0,0), false);
        Session sess3 = new Session("sess3", 1, LocalDateTime.of(2025,11,18,9,0,0), LocalDateTime.of(2025,11,18,11,0,0), false);
        Session sess4 = new Session("sess4", 1, LocalDateTime.of(2025,11,18,12,0,0), LocalDateTime.of(2025,11,18,14,0,0), false);

        // Add sessions to sections
        sections.get(0).addSession(sess1);
        sections.get(1).addSession(sess2);
        sections.get(2).addSession(sess3);
        sections.get(3).addSession(sess4);

        sessions.addAll(Arrays.asList(sess1, sess2, sess3, sess4));
        return sessions;
    }

    // -------------------- TimeSheet Entries --------------------
   public static List<TimeSheetEntry> seedTimeSheetEntries(List<Section> sections) {
    List<TimeSheetEntry> entries = new ArrayList<>();
    for (Section section : sections) {
        for (Session session : section.getSessions()) {
            TimeSheetEntry entry = new TimeSheetEntry(
                    "ts-" + session.getSessionId(),           // entryId
                    section.getSectionId(),                  // sectionId
                    session.getSessionId(),                  // sessionId
                    1,                                       // weekNumber
                    session.getActualStart(),                  // startTime
                    session.getActualEnd(),                    // endTime
                    false,                                   // makeup
                    false,                                   // leave
                    EntryStatus.PENDING_APPROVAL,                     // status
                    section.getInstructor().getName(),       // requestedBy
                    null                                     // remarks
            );
            entries.add(entry);
        }
    }
    return entries;
}

}
