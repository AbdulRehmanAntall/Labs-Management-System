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

public abstract class BaseService {

    protected final Database db = Database.getInstance();

    protected Section requireSection(String sectionId) {
        return db.getSections()
                .stream()
                .filter(section -> section.getSectionId().equalsIgnoreCase(sectionId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Section not found: " + sectionId));
    }

    protected Course requireCourse(String courseCode) {
        return db.getCourses()
                .stream()
                .filter(course -> course.getCourseCode().equalsIgnoreCase(courseCode))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + courseCode));
    }

    protected Instructor requireInstructor(String instructorId) {
        return db.getInstructors()
                .stream()
                .filter(instructor -> instructor.getInstructorId().equalsIgnoreCase(instructorId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Instructor not found: " + instructorId));
    }

    protected TA requireTA(String taId) {
        return db.getTas()
                .stream()
                .filter(ta -> ta.getTaId().equalsIgnoreCase(taId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("TA not found: " + taId));
    }

    protected Room requireRoom(String roomId) {
        return db.getRooms()
                .stream()
                .filter(room -> room.getRoomId().equalsIgnoreCase(roomId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Room not found: " + roomId));
    }

    protected Building requireBuilding(String buildingId) {
        return db.getBuildings()
                .stream()
                .filter(building -> building.getBuildingId().equalsIgnoreCase(buildingId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Building not found: " + buildingId));
    }

    protected int deriveWeekNumber(LocalDateTime dateTime) {
        if (dateTime == null) {
            return 0;
        }
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return dateTime.get(weekFields.weekOfWeekBasedYear());
    }

    protected String newIdentifier(String prefix) {
        return prefix + "-" + UUID.randomUUID();
    }

    protected void persistAll() {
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

    protected TimeSheetEntry requireTimeSheetEntry(String entryId) {
        return db.getTimeSheetEntries()
                .stream()
                .filter(entry -> entry.getEntryId().equalsIgnoreCase(entryId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("TimeSheet entry not found: " + entryId));
    }

    protected void addScheduleIfMissing(Schedule schedule) {
        if (schedule == null) {
            return;
        }
        if (!containsReference(db.getSchedules(), schedule)) {
            db.getSchedules().add(schedule);
        }
    }

    private <T> boolean containsReference(List<T> list, T item) {
        return list.stream().anyMatch(existing -> existing == item);
    }
}

