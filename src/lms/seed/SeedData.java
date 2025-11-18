package lms.seed;

import lms.storage.*;
import lms.model.*;
import java.time.LocalDateTime;
import java.util.Arrays;

public class SeedData {

    public static void seedDatabase() {
        Database db = Database.getInstance();

        // -------------------- Buildings and Rooms --------------------
        Building b1 = new Building("b1", "Engineering Block", "John Doe");
        Building b2 = new Building("b2", "Science Block", "Jane Smith");

        Room r1 = new Room("r1", "101", b1);
        Room r2 = new Room("r2", "102", b1);
        Room r3 = new Room("r3", "201", b2);
        Room r4 = new Room("r4", "202", b2);

        b1.setRooms(Arrays.asList(r1, r2));
        b2.setRooms(Arrays.asList(r3, r4));

        db.getBuildings().addAll(Arrays.asList(b1, b2));
        db.getRooms().addAll(Arrays.asList(r1, r2, r3, r4));

        // -------------------- Instructors and TAs --------------------
        Instructor ins1 = new Instructor("i1", "Dr. Smith");
        Instructor ins2 = new Instructor("i2", "Dr. Johnson");
        Instructor ins3 = new Instructor("i3", "Dr. Patel");

        TA ta1 = new TA("ta1", "Alice");
        TA ta2 = new TA("ta2", "Bob");
        TA ta3 = new TA("ta3", "Charlie");
        TA ta4 = new TA("ta4", "Diana");
        TA ta5 = new TA("ta5", "Eve");

        db.getInstructors().addAll(Arrays.asList(ins1, ins2, ins3));
        db.getTas().addAll(Arrays.asList(ta1, ta2, ta3, ta4, ta5));

        // -------------------- Academic Officer & HOD --------------------
        AcademicOfficer ao = new AcademicOfficer("Mr. Admin");
        HOD hod = new HOD("Dr. Head");

        db.getAcademicOfficers().add(ao);
        db.getHods().add(hod);

        // -------------------- Courses --------------------
        Course c1 = new Course("CS101", "Intro to CS");
        Course c2 = new Course("CS102", "Data Structures");
        Course c3 = new Course("CS103", "Algorithms");
        Course c4 = new Course("CS104", "Computer Networks");

        db.getCourses().addAll(Arrays.asList(c1, c2, c3, c4));

        // -------------------- Schedules --------------------
        Schedule sched1 = new Schedule(LocalDateTime.of(2025,11,17,10,0), LocalDateTime.of(2025,11,17,12,0));
        Schedule sched2 = new Schedule(LocalDateTime.of(2025,11,17,13,0), LocalDateTime.of(2025,11,17,15,0));
        Schedule sched3 = new Schedule(LocalDateTime.of(2025,11,18,9,0), LocalDateTime.of(2025,11,18,11,0));
        Schedule sched4 = new Schedule(LocalDateTime.of(2025,11,18,12,0), LocalDateTime.of(2025,11,18,14,0));

        db.getSchedules().addAll(Arrays.asList(sched1, sched2, sched3, sched4));

        // -------------------- Sections --------------------
        Section sec1 = new Section("S1", c1, ins1, Arrays.asList(ta1, ta2), r1, sched1);
        Section sec2 = new Section("S2", c2, ins2, Arrays.asList(ta3), r2, sched2);
        Section sec3 = new Section("S3", c3, ins1, Arrays.asList(ta2, ta4), r3, sched3);
        Section sec4 = new Section("S4", c4, ins3, Arrays.asList(ta5), r4, sched4);

        db.getSections().addAll(Arrays.asList(sec1, sec2, sec3, sec4));

        // -------------------- Sessions --------------------
        Session sess1 = new Session("sess1", 1, LocalDateTime.of(2025,11,17,10,0,0), LocalDateTime.of(2025,11,17,12,0,0), false);
        Session sess2 = new Session("sess2", 1, LocalDateTime.of(2025,11,17,13,0,0), LocalDateTime.of(2025,11,17,15,0,0), false);
        Session sess3 = new Session("sess3", 1, LocalDateTime.of(2025,11,18,9,0,0), LocalDateTime.of(2025,11,18,11,0,0), false);
        Session sess4 = new Session("sess4", 1, LocalDateTime.of(2025,11,18,12,0,0), LocalDateTime.of(2025,11,18,14,0,0), false);

        db.getSessions().addAll(Arrays.asList(sess1, sess2, sess3, sess4));

        // Link sessions to sections
        sec1.addSession(sess1);
        sec2.addSession(sess2);
        sec3.addSession(sess3);
        sec4.addSession(sess4);

        System.out.println("Extended seeding completed!");
    }
}
