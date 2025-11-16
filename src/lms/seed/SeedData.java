package lms.seed;

import lms.model.*;
import lms.storage.BinaryStore;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SeedData {

    public static void seed() {
        // Create buildings and rooms
        Building buildingA = new Building("B1", "Engineering Block", "Ali");
        Room room101 = new Room("R1", "101", buildingA);

        // Create instructors and TAs
        Instructor instructor1 = new Instructor("I1", "Dr. Ahmed");
        TA ta1 = new TA("TA1", "Sara");
        TA ta2 = new TA("TA2", "Ali");

        // Create course
        Course course1 = new Course("CS101", "Intro to Programming");

        // Create schedule
        Schedule schedule = new Schedule(LocalDateTime.of(2025,11,17,9,0),
                                         LocalDateTime.of(2025,11,17,11,0));

        // Create section
        List<TA> tas = new ArrayList<>();
        tas.add(ta1);
        tas.add(ta2);

        Section section1 = new Section("S1", course1, instructor1, tas, room101, schedule);

        // Add some sessions
        section1.addSession(new Session("S1-1", 1,
                LocalDateTime.of(2025,11,17,9,0),
                LocalDateTime.of(2025,11,17,11,0),
                false));

        List<Section> sections = new ArrayList<>();
        sections.add(section1);

        // Save sections
        BinaryStore.saveSections(sections, "sections.bin");

        // Load sections to verify
        List<Section> loadedSections = BinaryStore.loadSections("sections.bin");
        System.out.println("Loaded Sections:");
        loadedSections.forEach(System.out::println);
    }

    public static void main(String[] args) {
        seed();
    }
}
