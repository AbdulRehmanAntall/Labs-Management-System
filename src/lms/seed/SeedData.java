package lms.seed;

import lms.storage.*;
import lms.model.*;
import java.time.LocalDateTime;
import java.util.Arrays;

public class SeedData {

    public static void seedDatabase() {
        Database db = Database.getInstance();

        // 1. Buildings and Rooms
        Building b1 = new Building("b1", "Engineering Block", "John Doe");
        Room r1 = new Room("r1", "101", b1);
        b1.setRooms(Arrays.asList(r1));

        db.getBuildings().add(b1);
        db.getRooms().add(r1);

        // 2. Instructors and TAs
        Instructor ins1 = new Instructor("i1", "Dr. Smith");
        TA ta1 = new TA("ta1", "Alice");
        TA ta2 = new TA("ta2", "Bob");

        db.getInstructors().add(ins1);
        db.getTas().add(ta1);
        db.getTas().add(ta2);

        // 3. Academic Officer & HOD
        AcademicOfficer ao = new AcademicOfficer("Mr. Admin");
        HOD hod = new HOD("Dr. Head");

        db.getAcademicOfficers().add(ao);
        db.getHods().add(hod);

        // 4. Course
        Course c1 = new Course("CS101", "Intro to CS");
        db.getCourses().add(c1);

        // 5. Schedule
        Schedule sched = new Schedule(LocalDateTime.of(2025,11,17,10,0),
                                      LocalDateTime.of(2025,11,17,12,0));
        db.getSchedules().add(sched);

        // 6. Section
        Section sec1 = new Section("S1", c1, ins1, Arrays.asList(ta1, ta2), r1, sched);
        db.getSections().add(sec1);

        // 7. Session
        Session sess1 = new Session("sess1", 1, LocalDateTime.of(2025, 11, 17, 10, 0, 0), LocalDateTime.of(2025, 11, 17, 12, 0, 0), false);
        db.getSessions().add(sess1);
        sec1.addSession(sess1);

        System.out.println("Seeding completed!");
    }
}
