package lms.service;

import lms.model.Section;
import lms.model.TimeSheetEntry;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class InstructorService extends BaseService {

    public List<Section> getSectionsForInstructor(String instructorId) {
        return db.getSections()
                .stream()
                .filter(section -> section.getInstructor() != null
                        && section.getInstructor().getInstructorId().equalsIgnoreCase(instructorId))
                .collect(Collectors.toList());
    }

    public TimeSheetEntry submitMakeupRequest(String instructorId,
                                              String sectionId,
                                              LocalDateTime start,
                                              LocalDateTime end,
                                              String remarks) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Start and end times are required for a makeup request");
        }
        Section section = requireSection(sectionId);
        if (section.getInstructor() == null
                || !section.getInstructor().getInstructorId().equalsIgnoreCase(instructorId)) {
            throw new IllegalArgumentException("Instructor is not assigned to this section");
        }
        TimeSheetEntry entry = new TimeSheetEntry(
                newIdentifier("req"),
                sectionId,
                null,
                deriveWeekNumber(start),
                start,
                end,
                true,
                false,
                TimeSheetEntry.EntryStatus.PENDING_APPROVAL,
                instructorId,
                remarks
        );
        db.getTimeSheetEntries().add(entry);
        persistAll();
        return entry;
    }

    public List<TimeSheetEntry> getRequestsForInstructor(String instructorId) {
        return db.getTimeSheetEntries()
                .stream()
                .filter(entry -> instructorId.equalsIgnoreCase(entry.getRequestedBy()))
                .collect(Collectors.toList());
    }
}

