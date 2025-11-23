package lms.seed;

import lms.model.*;
import lms.model.TimeSheetEntry.EntryStatus;
import lms.storage.Database;

import java.security.KeyStore.Entry;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * utility class responsible for initializing the application's data store
 * with sample (seed) data for testing and initial setup.
 * all seed methods create lists of model objects.
 */
public class SeedData {

    /**
     * orchestrates the entire data seeding process by calling individual
     * seed methods and setting the resulting lists on the provided Database instance.
     *
     * @param db the Database singleton instance to populate.
     */
    public static void seedDatabase(Database db) {
        //1.seed foundational entities (Buildings, Rooms)
        List<Building> buildings = seedBuildings();
        db.setBuildings(buildings);

        List<Room> rooms = seedRooms(buildings);
        db.setRooms(rooms);

        //2.seed personnel (Instructors, TAs, AOs, HODs)
        List<Instructor> instructors = seedInstructors();
        db.setInstructors(instructors);

        List<TA> tas = seedTAs();
        db.setTas(tas);

        db.setAcademicOfficers(seedAOs());
        db.setHods(seedHODs());
        
        //3.seed courses and schedules
        db.setCourses(seedCourses());
        List<Schedule> schedules = seedSchedules();
        db.setSchedules(schedules);

        //4.seed complex entities that depend on others (Sections, Sessions)
        List<Section> sections = seedSections(db.getCourses(), instructors, tas, rooms, schedules);
        db.setSections(sections);

        List<Session> sessions = seedSessions(sections);
        db.setSessions(sessions);

        //5.seed transactional/log data (TimeSheet Entries)
        List<TimeSheetEntry> timeSheets = seedTimeSheetEntries(sections);
        db.setTimeSheetEntries(timeSheets);

        System.out.println("Database seeding completed!");
    }

    // -------------------- Buildings and Rooms --------------------

    /**
     * creates and returns a list of sample Building objects.
     * @return the list of seeded buildings.
     */
    public static List<Building> seedBuildings() {
        Building b1 = new Building("b1", "Engineering Block", "John Doe");
        Building b2 = new Building("b2", "Science Block", "Jane Smith");
        return Arrays.asList(b1, b2);
    }

    /**
     * creates and returns a list of sample Room objects.
     * also links the rooms back to their respective Building objects.
     * @param buildings the previously seeded list of buildings.
     * @return the list of seeded rooms.
     */
    public static List<Room> seedRooms(List<Building> buildings) {
        //creates rooms and assigns them to the first and second buildings
        Room r1 = new Room("r1", "101", buildings.get(0));
        Room r2 = new Room("r2", "102", buildings.get(0));
        Room r3 = new Room("r3", "201", buildings.get(1));
        Room r4 = new Room("r4", "202", buildings.get(1));

        //link the room lists back to the building objects
        buildings.get(0).setRooms(Arrays.asList(r1, r2));
        buildings.get(1).setRooms(Arrays.asList(r3, r4));

        return Arrays.asList(r1, r2, r3, r4);
    }

    // -------------------- Instructors and TAs --------------------

    /**
     * creates and returns a list of sample Instructor objects.
     * @return the list of seeded instructors.
     */
    public static List<Instructor> seedInstructors() {
        Instructor ins1 = new Instructor("i1", "Dr. Smith");
        Instructor ins2 = new Instructor("i2", "Dr. Johnson");
        Instructor ins3 = new Instructor("i3", "Dr. Patel");
        return Arrays.asList(ins1, ins2, ins3);
    }

    /**
     * creates and returns a list of sample TA (Teaching Assistant) objects.
     * @return the list of seeded TAs.
     */
    public static List<TA> seedTAs() {
        TA ta1 = new TA("ta1", "Alice");
        TA ta2 = new TA("ta2", "Bob");
        TA ta3 = new TA("ta3", "Charlie");
        TA ta4 = new TA("ta4", "Diana");
        TA ta5 = new TA("ta5", "Eve");
        return Arrays.asList(ta1, ta2, ta3, ta4, ta5);
    }

    // -------------------- Academic Officers & HODs --------------------

    /**
     * creates and returns a list of sample AcademicOfficer objects.
     * @return the list of seeded AOs.
     */
    public static List<AcademicOfficer> seedAOs() {
        return List.of(new AcademicOfficer("Mr. Admin"));
    }

    /**
     * creates and returns a list of sample HOD (Head of Department) objects.
     * @return the list of seeded HODs.
     */
    public static List<HOD> seedHODs() {
        return List.of(new HOD("Dr. Head"));
    }

    // -------------------- Courses --------------------

    /**
     * creates and returns a list of sample Course objects.
     * @return the list of seeded courses.
     */
    public static List<Course> seedCourses() {
        Course c1 = new Course("CS101", "Intro to CS");
        Course c2 = new Course("CS102", "Data Structures");
        Course c3 = new Course("CS103", "Algorithms");
        Course c4 = new Course("CS104", "Computer Networks");
        return Arrays.asList(c1, c2, c3, c4);
    }

    // -------------------- Schedules --------------------

    /**
     * creates and returns a list of sample Schedule objects with start and end times.
     * @return the list of seeded schedules.
     */
    public static List<Schedule> seedSchedules() {
        //monday, 17th nov, 10:00-12:00
        Schedule sched1 = new Schedule(LocalDateTime.of(2025,11,17,10,0), LocalDateTime.of(2025,11,17,12,0));
        //monday, 17th nov, 13:00-15:00
        Schedule sched2 = new Schedule(LocalDateTime.of(2025,11,17,13,0), LocalDateTime.of(2025,11,17,15,0));
        //tuesday, 18th nov, 9:00-11:00
        Schedule sched3 = new Schedule(LocalDateTime.of(2025,11,18,9,0), LocalDateTime.of(2025,11,18,11,0));
        //tuesday, 18th nov, 12:00-14:00
        Schedule sched4 = new Schedule(LocalDateTime.of(2025,11,18,12,0), LocalDateTime.of(2025,11,18,14,0));
        return Arrays.asList(sched1, sched2, sched3, sched4);
    }

    // -------------------- Sections --------------------

    /**
     * creates and returns a list of sample Section objects.
     * sections link courses, instructors, TAs, rooms, and schedules.
     *
     * @param courses the list of courses.
     * @param instructors the list of instructors.
     * @param tas the list of TAs.
     * @param rooms the list of rooms.
     * @param schedules the list of schedules.
     * @return the list of seeded sections.
     */
    public static List<Section> seedSections(List<Course> courses, List<Instructor> instructors, List<TA> tas,
                                             List<Room> rooms, List<Schedule> schedules) {
        //section 1: CS101, Dr. Smith, TA Alice & Bob, Room 101, Schedule 1
        Section sec1 = new Section("S1", courses.get(0), instructors.get(0),
                                        Arrays.asList(tas.get(0), tas.get(1)), rooms.get(0), schedules.get(0));
        //section 2: CS102, Dr. Johnson, TA Charlie, Room 102, Schedule 2
        Section sec2 = new Section("S2", courses.get(1), instructors.get(1),
                                        Arrays.asList(tas.get(2)), rooms.get(1), schedules.get(1));
        //section 3: CS103, Dr. Smith, TA Bob & Diana, Room 201, Schedule 3
        Section sec3 = new Section("S3", courses.get(2), instructors.get(0),
                                        Arrays.asList(tas.get(1), tas.get(3)), rooms.get(2), schedules.get(2));
        //section 4: CS104, Dr. Patel, TA Eve, Room 202, Schedule 4
        Section sec4 = new Section("S4", courses.get(3), instructors.get(2),
                                        Arrays.asList(tas.get(4)), rooms.get(3), schedules.get(3));
        return Arrays.asList(sec1, sec2, sec3, sec4);
    }

    // -------------------- Sessions --------------------

    /**
     * creates and returns a list of sample Session objects.
     * sessions are added to their respective Section objects.
     *
     * @param sections the list of sections to create sessions for.
     * @return the list of seeded sessions.
     */
    public static List<Session> seedSessions(List<Section> sections) {
        List<Session> sessions = new ArrayList<>();
        //sessions created using the schedule times for week 1
        Session sess1 = new Session("sess1", 1, LocalDateTime.of(2025,11,17,10,0,0), LocalDateTime.of(2025,11,17,12,0,0), false);
        Session sess2 = new Session("sess2", 1, LocalDateTime.of(2025,11,17,13,0,0), LocalDateTime.of(2025,11,17,15,0,0), false);
        Session sess3 = new Session("sess3", 1, LocalDateTime.of(2025,11,18,9,0,0), LocalDateTime.of(2025,11,18,11,0,0), false);
        Session sess4 = new Session("sess4", 1, LocalDateTime.of(2025,11,18,12,0,0), LocalDateTime.of(2025,11,18,14,0,0), false);

        //add sessions to sections (maintains bidirectional link)
        sections.get(0).addSession(sess1);
        sections.get(1).addSession(sess2);
        sections.get(2).addSession(sess3);
        sections.get(3).addSession(sess4);

        sessions.addAll(Arrays.asList(sess1, sess2, sess3, sess4));
        return sessions;
    }

    // -------------------- TimeSheet Entries --------------------

    /**
     * creates and returns a list of TimeSheetEntry objects.
     * one timesheet entry is created for every seeded session,
     * initially setting the status to PENDING_APPROVAL by the instructor.
     *
     * @param sections the list of sections containing sessions.
     * @return the list of seeded timesheet entries.
     */
   public static List<TimeSheetEntry> seedTimeSheetEntries(List<Section> sections) {
    List<TimeSheetEntry> entries = new ArrayList<>();
    //iterate over all sections
    for (Section section : sections) {
        //iterate over all sessions within the section
        for (Session session : section.getSessions()) {
            //create a timesheet entry linked to the session
            TimeSheetEntry entry = new TimeSheetEntry(
                    "ts-" + session.getSessionId(),              //entryId (unique ID based on session ID)
                    section.getSectionId(),                     //sectionId
                    session.getSessionId(),                     //sessionId
                    1,                                          //weekNumber (hardcoded for seed data)
                    session.getActualStart(),                   //startTime (from session)
                    session.getActualEnd(),                     //endTime (from session)
                    false,                                      //makeup (is not a makeup session)
                    false,                                      //leave (is not a leave request)
                    EntryStatus.PENDING_APPROVAL,               //status (initial state for approval flow)
                    section.getInstructor().getName(),          //requestedBy (the instructor name)
                    null                                        //remarks (initially null)
            );
            entries.add(entry);
        }
    }
    return entries;
}

}