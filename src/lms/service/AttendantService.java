package lms.service;

import lms.model.Section;
import lms.model.Session;
import lms.model.TimeSheetEntry;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AttendantService extends BaseService {

    public List<Section> getSectionsForBuilding(String buildingId) {
        String targetId = requireBuilding(buildingId).getBuildingId();
        return db.getSections()
                .stream()
                .filter(section -> section.getRoom() != null
                        && section.getRoom().getBuilding().getBuildingId().equalsIgnoreCase(targetId))
                .collect(Collectors.toList());
    }

    public Session recordActualTimes(String sectionId,
                                     int weekNumber,
                                     LocalDateTime actualStart,
                                     LocalDateTime actualEnd) {
        if (actualStart == null || actualEnd == null) {
            throw new IllegalArgumentException("Actual start and end times are required");
        }
        Section section = requireSection(sectionId);
        Session session = findOrCreateSession(section, weekNumber, false);
        session.setActualStart(actualStart);
        session.setActualEnd(actualEnd);
        TimeSheetEntry entry = upsertTimeSheetEntry(section.getSectionId(),
                session,
                false,
                false,
                TimeSheetEntry.EntryStatus.APPROVED,
                "Attendant");
        entry.setRemarks("Recorded actual session for week " + weekNumber);
        persistAll();
        return session;
    }

    public Session addMakeupSession(String sectionId,
                                    LocalDateTime start,
                                    LocalDateTime end,
                                    String remarks) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Start and end times are required");
        }
        Section section = requireSection(sectionId);
        int weekNumber = deriveWeekNumber(start);
        Session session = new Session(newIdentifier("makeup"), weekNumber, start, end, true);
        section.addSession(session);
        db.getSessions().add(session);
        TimeSheetEntry entry = upsertTimeSheetEntry(section.getSectionId(),
                session,
                true,
                false,
                TimeSheetEntry.EntryStatus.APPROVED,
                "Attendant");
        entry.setRemarks(remarks != null ? remarks : "Makeup session recorded");
        persistAll();
        return session;
    }

    private Session findOrCreateSession(Section section, int weekNumber, boolean makeup) {
        Optional<Session> existing = section.getSessions()
                .stream()
                .filter(session -> session.getWeekNumber() == weekNumber && session.isMakeup() == makeup)
                .findFirst();
        if (existing.isPresent()) {
            return existing.get();
        }
        Session session = new Session(
                newIdentifier("sess"),
                weekNumber,
                null,
                null,
                makeup
        );
        section.addSession(session);
        db.getSessions().add(session);
        return session;
    }

    private TimeSheetEntry upsertTimeSheetEntry(String sectionId,
                                                Session session,
                                                boolean makeup,
                                                boolean leave,
                                                TimeSheetEntry.EntryStatus status,
                                                String actor) {
        Optional<TimeSheetEntry> existing = db.getTimeSheetEntries()
                .stream()
                .filter(entry -> entry.getSessionId() != null
                        && entry.getSessionId().equals(session.getSessionId()))
                .findFirst();
        if (existing.isPresent()) {
            TimeSheetEntry entry = existing.get();
            entry.setStartTime(session.getActualStart());
            entry.setEndTime(session.getActualEnd());
            entry.setStatus(status);
            entry.setMakeup(makeup);
            entry.setLeave(leave);
            entry.setRequestedBy(actor);
            return entry;
        }
        TimeSheetEntry entry = new TimeSheetEntry(
                newIdentifier("ts"),
                sectionId,
                session.getSessionId(),
                session.getWeekNumber(),
                session.getActualStart(),
                session.getActualEnd(),
                makeup,
                leave,
                status,
                actor,
                null
        );
        db.getTimeSheetEntries().add(entry);
        return entry;
    }
}

