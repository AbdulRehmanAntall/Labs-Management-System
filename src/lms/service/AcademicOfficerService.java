package lms.service;

import lms.model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class AcademicOfficerService extends BaseService {

    public Section createSection(String sectionId,
                                 String courseCode,
                                 String instructorId,
                                 List<String> taIds,
                                 String roomId,
                                 LocalDateTime expectedStart,
                                 LocalDateTime expectedEnd) {
        if (sectionExists(sectionId)) {
            throw new IllegalArgumentException("Section already exists: " + sectionId);
        }

        Course course = requireCourse(courseCode);
        Instructor instructor = requireInstructor(instructorId);
        Room room = requireRoom(roomId);
        Schedule schedule = new Schedule(expectedStart, expectedEnd);
        addScheduleIfMissing(schedule);

        List<TA> tas = resolveTas(taIds);

        Section section = new Section(sectionId, course, instructor, tas, room, schedule);
        db.getSections().add(section);
        persistAll();
        return section;
    }

    public Section updateSection(String sectionId,
                                 String courseCode,
                                 String instructorId,
                                 List<String> taIds,
                                 String roomId,
                                 LocalDateTime expectedStart,
                                 LocalDateTime expectedEnd) {
        Section section = requireSection(sectionId);
        if (courseCode != null && !courseCode.isBlank()) {
            section.setCourse(requireCourse(courseCode));
        }
        if (instructorId != null && !instructorId.isBlank()) {
            section.setInstructor(requireInstructor(instructorId));
        }
        if (taIds != null && !taIds.isEmpty()) {
            section.setTaList(resolveTas(taIds));
        }
        if (roomId != null && !roomId.isBlank()) {
            section.setRoom(requireRoom(roomId));
        }
        if (expectedStart != null && expectedEnd != null) {
            Schedule schedule = section.getWeeklySchedule();
            if (schedule == null) {
                schedule = new Schedule(expectedStart, expectedEnd);
                addScheduleIfMissing(schedule);
                section.setWeeklySchedule(schedule);
            } else {
                schedule.setExpectedStart(expectedStart);
                schedule.setExpectedEnd(expectedEnd);
            }
        }
        persistAll();
        return section;
    }

    public void assignInstructor(String sectionId, String instructorId) {
        Section section = requireSection(sectionId);
        section.setInstructor(requireInstructor(instructorId));
        persistAll();
    }

    public void assignTAs(String sectionId, List<String> taIds) {
        Section section = requireSection(sectionId);
        section.setTaList(resolveTas(taIds));
        persistAll();
    }

    public void assignRoom(String sectionId, String roomId) {
        Section section = requireSection(sectionId);
        Room room = requireRoom(roomId);
        section.setRoom(room);
        persistAll();
    }

    public void assignRoomInBuilding(String sectionId, String buildingId, String roomId) {
        Section section = requireSection(sectionId);
        Building building = requireBuilding(buildingId);
        Room room = requireRoom(roomId);
        if (!Objects.equals(room.getBuilding().getBuildingId(), building.getBuildingId())) {
            throw new IllegalArgumentException("Room " + room.getRoomNumber() + " is not in building " + building.getName());
        }
        section.setRoom(room);
        persistAll();
    }

    public void updateWeeklySchedule(String sectionId,
                                     LocalDateTime expectedStart,
                                     LocalDateTime expectedEnd) {
        if (expectedStart == null || expectedEnd == null) {
            throw new IllegalArgumentException("Schedule requires both start and end times");
        }
        Section section = requireSection(sectionId);
        Schedule schedule = section.getWeeklySchedule();
        if (schedule == null) {
            schedule = new Schedule(expectedStart, expectedEnd);
            addScheduleIfMissing(schedule);
            section.setWeeklySchedule(schedule);
        } else {
            schedule.setExpectedStart(expectedStart);
            schedule.setExpectedEnd(expectedEnd);
        }
        persistAll();
    }

    public List<Section> getSections() {
        return new ArrayList<>(db.getSections());
    }

    public List<TimeSheetEntry> getPendingMakeupEntries() {
        return db.getTimeSheetEntries()
                .stream()
                .filter(entry -> entry.getStatus() == TimeSheetEntry.EntryStatus.PENDING_APPROVAL)
                .collect(Collectors.toList());
    }

    public void updateMakeupRequestStatus(String entryId, boolean approve, String remarks) {
        TimeSheetEntry entry = requireTimeSheetEntry(entryId);
        entry.setRemarks(remarks);
        if (approve) {
            entry.setStatus(TimeSheetEntry.EntryStatus.APPROVED);
            entry.setMakeup(true);
            entry.setLeave(false);
            Section section = requireSection(entry.getSectionId());
            Session session = new Session(
                    newIdentifier("makeup"),
                    deriveWeekNumber(entry.getStartTime()),
                    entry.getStartTime(),
                    entry.getEndTime(),
                    true
            );
            section.addSession(session);
            db.getSessions().add(session);
            entry.setSessionId(session.getSessionId());
        } else {
            entry.setStatus(TimeSheetEntry.EntryStatus.REJECTED);
        }
        persistAll();
    }

    private boolean sectionExists(String sectionId) {
        return db.getSections()
                .stream()
                .anyMatch(section -> section.getSectionId().equalsIgnoreCase(sectionId));
    }

    private List<TA> resolveTas(List<String> taIds) {
        if (taIds == null) {
            return new ArrayList<>();
        }
        return taIds.stream()
                .filter(id -> id != null && !id.isBlank())
                .map(this::requireTA)
                .distinct()
                .collect(Collectors.toList());
    }
}

