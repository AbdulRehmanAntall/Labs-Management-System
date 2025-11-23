package lms.service;

import lms.model.*;
import lms.storage.BinaryStore;
import lms.storage.Database;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.temporal.WeekFields;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/**
 * abstract base class for all service classes in the Learning Management System (LMS).
 * it provides common utility methods for database access, entity validation (require methods),
 * unique ID generation, week number derivation, and persistence operations.
 */
public abstract class BaseService {

    //the singleton instance of the central database/data store
    protected final Database db = Database.getInstance();

    /**
     * retrieves a Section by its ID, throwing an exception if not found.
     * this ensures that service methods only operate on valid, existing entities.
     *
     * @param sectionId the ID of the section to retrieve.
     * @return the found Section object.
     * @throws IllegalArgumentException if no section matches the given ID.
     */
    protected Section requireSection(String sectionId) {
        return db.getSections()
                .stream()
                .filter(section -> section.getSectionId().equalsIgnoreCase(sectionId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Section not found: " + sectionId));
    }

    /**
     * retrieves a Course by its code, throwing an exception if not found.
     *
     * @param courseCode the code of the course to retrieve.
     * @return the found Course object.
     * @throws IllegalArgumentException if no course matches the given code.
     */
    protected Course requireCourse(String courseCode) {
        return db.getCourses()
                .stream()
                .filter(course -> course.getCourseCode().equalsIgnoreCase(courseCode))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + courseCode));
    }

    /**
     * retrieves an Instructor by their ID, throwing an exception if not found.
     *
     * @param instructorId the ID of the instructor to retrieve.
     * @return the found Instructor object.
     * @throws IllegalArgumentException if no instructor matches the given ID.
     */
    protected Instructor requireInstructor(String instructorId) {
        return db.getInstructors()
                .stream()
                .filter(instructor -> instructor.getInstructorId().equalsIgnoreCase(instructorId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Instructor not found: " + instructorId));
    }

    /**
     * retrieves a Teaching Assistant (TA) by their ID, throwing an exception if not found.
     *
     * @param taId the ID of the TA to retrieve.
     * @return the found TA object.
     * @throws IllegalArgumentException if no TA matches the given ID.
     */
    protected TA requireTA(String taId) {
        return db.getTas()
                .stream()
                .filter(ta -> ta.getTaId().equalsIgnoreCase(taId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("TA not found: " + taId));
    }

    /**
     * retrieves a Room by its ID, throwing an exception if not found.
     *
     * @param roomId the ID of the room to retrieve.
     * @return the found Room object.
     * @throws IllegalArgumentException if no room matches the given ID.
     */
    protected Room requireRoom(String roomId) {
        return db.getRooms()
                .stream()
                .filter(room -> room.getRoomId().equalsIgnoreCase(roomId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Room not found: " + roomId));
    }

    /**
     * retrieves a Building by its ID, throwing an exception if not found.
     *
     * @param buildingId the ID of the building to retrieve.
     * @return the found Building object.
     * @throws IllegalArgumentException if no building matches the given ID.
     */
    protected Building requireBuilding(String buildingId) {
        return db.getBuildings()
                .stream()
                .filter(building -> building.getBuildingId().equalsIgnoreCase(buildingId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Building not found: " + buildingId));
    }

    /**
     * derives the week number (week of year) from a LocalDateTime object.
     * uses the system's default locale for week fields (e.g., first day of week).
     *
     * @param dateTime the date and time to inspect.
     * @return the week number (1-52/53), or 0 if the input is null.
     */
    protected int deriveWeekNumber(LocalDateTime dateTime) {
        if (dateTime == null) {
            return 0;
        }
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return dateTime.get(weekFields.weekOfWeekBasedYear());
    }

    /**
     * generates a new unique identifier string using a provided prefix and a UUID.
     *
     * @param prefix the short string prefix for the ID (e.g., "section", "makeup").
     * @return the generated ID string.
     */
    protected String newIdentifier(String prefix) {
        //UUID.randomUUID() generates a cryptographically strong 128-bit identifier
        return prefix + "-" + UUID.randomUUID();
    }

    /**
     * persists the entire state of the Database singleton to disk using BinaryStore.
     * this must be called after any operation that modifies the database collections.
     */
    protected void persistAll() {
        //saves each list of entities to a separate binary file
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
    }

    /**
     * retrieves a TimeSheetEntry by its ID, throwing an exception if not found.
     *
     * @param entryId the ID of the timesheet entry to retrieve.
     * @return the found TimeSheetEntry object.
     * @throws IllegalArgumentException if no entry matches the given ID.
     */
    protected TimeSheetEntry requireTimeSheetEntry(String entryId) {
        return db.getTimeSheetEntries()
                .stream()
                .filter(entry -> entry.getEntryId().equalsIgnoreCase(entryId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("TimeSheet entry not found: " + entryId));
    }

    /**
     * adds a Schedule object to the database's schedule list only if it is not already present.
     * uses reference equality to check for existing schedules.
     *
     * @param schedule the schedule object to potentially add.
     */
    protected void addScheduleIfMissing(Schedule schedule) {
        if (schedule == null) {
            return;
        }
        //check for exact reference equality
        if (!containsReference(db.getSchedules(), schedule)) {
            db.getSchedules().add(schedule);
        }
    }

    /**
     * checks if a given item reference exists within a list of objects.
     * this uses reference comparison (==) rather than value equality (equals()).
     *
     * @param list the list to search within.
     * @param item the item reference to look for.
     * @param <T> the type of the list elements.
     * @return true if the exact reference is found, false otherwise.
     */
    private <T> boolean containsReference(List<T> list, T item) {
        return list.stream().anyMatch(existing -> existing == item);
    }
}