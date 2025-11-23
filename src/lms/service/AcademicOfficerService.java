package lms.service;

import lms.model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * service layer class for operations managed by an Academic Officer.
 * this class handles the creation, updating, and assignment of resources
 * to Sections, as well as managing TimeSheet and makeup session approvals.
 * it extends BaseService to inherit database access (db) and utility methods.
 */
public class AcademicOfficerService extends BaseService {

    /**
     * creates a new Section and persists it to the database.
     * performs necessary checks for existence and resolves related entities.
     *
     * @param sectionId the unique ID for the new section.
     * @param courseCode the code of the course this section belongs to.
     * @param instructorId the ID of the primary instructor.
     * @param taIds a list of IDs for teaching assistants.
     * @param roomId the ID of the room assigned to the section.
     * @param expectedStart the expected start date/time for the weekly schedule.
     * @param expectedEnd the expected end date/time for the weekly schedule.
     * @return the newly created Section object.
     * @throws IllegalArgumentException if the sectionId already exists.
     */
    public Section createSection(String sectionId,
                                 String courseCode,
                                 String instructorId,
                                 List<String> taIds,
                                 String roomId,
                                 LocalDateTime expectedStart,
                                 LocalDateTime expectedEnd) {
        //1.check for existing section
        if (sectionExists(sectionId)) {
            throw new IllegalArgumentException("Section already exists: " + sectionId);
        }

        //2.resolve mandatory entities (throws exception if not found)
        Course course = requireCourse(courseCode);
        Instructor instructor = requireInstructor(instructorId);
        Room room = requireRoom(roomId);
        
        //3.create and store schedule
        Schedule schedule = new Schedule(expectedStart, expectedEnd);
        //add schedule to the global list if it's a new unique schedule
        addScheduleIfMissing(schedule);

        //4.resolve optional TAs
        List<TA> tas = resolveTas(taIds);

        //5.create, store, and return the section
        Section section = new Section(sectionId, course, instructor, tas, room, schedule);
        db.getSections().add(section);
        persistAll(); //persist changes to the database/storage
        return section;
    }

    /**
     * updates an existing Section with non-null/non-blank parameters.
     * only fields where new data is provided will be changed.
     *
     * @param sectionId the ID of the section to update.
     * @param courseCode new course code (optional).
     * @param instructorId new instructor ID (optional).
     * @param taIds new list of TA IDs (optional).
     * @param roomId new room ID (optional).
     * @param expectedStart new expected start time (optional, requires expectedEnd).
     * @param expectedEnd new expected end time (optional, requires expectedStart).
     * @return the updated Section object.
     */
    public Section updateSection(String sectionId,
                                 String courseCode,
                                 String instructorId,
                                 List<String> taIds,
                                 String roomId,
                                 LocalDateTime expectedStart,
                                 LocalDateTime expectedEnd) {
        //retrieve the existing section (throws exception if not found)
        Section section = requireSection(sectionId);
        
        //update Course
        if (courseCode != null && !courseCode.isBlank()) {
            section.setCourse(requireCourse(courseCode));
        }
        //update Instructor
        if (instructorId != null && !instructorId.isBlank()) {
            section.setInstructor(requireInstructor(instructorId));
        }
        //update TAs
        if (taIds != null && !taIds.isEmpty()) {
            //resolve TA IDs to TA objects and set the new list
            section.setTaList(resolveTas(taIds));
        }
        //update Room
        if (roomId != null && !roomId.isBlank()) {
            section.setRoom(requireRoom(roomId));
        }
        
        //update Schedule (requires both start and end times to be present)
        if (expectedStart != null && expectedEnd != null) {
            Schedule schedule = section.getWeeklySchedule();
            if (schedule == null) {
                //if no schedule exists, create a new one and link it
                schedule = new Schedule(expectedStart, expectedEnd);
                addScheduleIfMissing(schedule);
                section.setWeeklySchedule(schedule);
            } else {
                //if a schedule exists, update its times in place
                schedule.setExpectedStart(expectedStart);
                schedule.setExpectedEnd(expectedEnd);
            }
        }
        
        persistAll(); //save all changes
        return section;
    }

    /**
     * assigns a new Instructor to an existing section.
     *
     * @param sectionId the ID of the section to modify.
     * @param instructorId the ID of the new instructor.
     */
    public void assignInstructor(String sectionId, String instructorId) {
        Section section = requireSection(sectionId);
        section.setInstructor(requireInstructor(instructorId));
        persistAll();
    }

    /**
     * assigns a new list of TAs to an existing section, replacing the current list.
     *
     * @param sectionId the ID of the section to modify.
     * @param taIds the list of IDs for the TAs to be assigned.
     */
    public void assignTAs(String sectionId, List<String> taIds) {
        Section section = requireSection(sectionId);
        //resolve IDs to TA objects and set the new list
        section.setTaList(resolveTas(taIds));
        persistAll();
    }

    /**
     * assigns a new Room to an existing section.
     *
     * @param sectionId the ID of the section to modify.
     * @param roomId the ID of the new room.
     */
    public void assignRoom(String sectionId, String roomId) {
        Section section = requireSection(sectionId);
        Room room = requireRoom(roomId);
        section.setRoom(room);
        persistAll();
    }

    /**
     * assigns a room to a section, first verifying that the room belongs to the specified building.
     *
     * @param sectionId the ID of the section to modify.
     * @param buildingId the ID of the expected building.
     * @param roomId the ID of the room to assign.
     * @throws IllegalArgumentException if the room is not found in the specified building.
     */
    public void assignRoomInBuilding(String sectionId, String buildingId, String roomId) {
        Section section = requireSection(sectionId);
        Building building = requireBuilding(buildingId);
        Room room = requireRoom(roomId);
        
        //check if the retrieved room belongs to the specified building
        if (!Objects.equals(room.getBuilding().getBuildingId(), building.getBuildingId())) {
            throw new IllegalArgumentException("Room " + room.getRoomNumber() + " is not in building " + building.getName());
        }
        
        section.setRoom(room);
        persistAll();
    }

    /**
     * updates the weekly schedule (start and end times) for a section.
     * creates a schedule object if one does not already exist for the section.
     *
     * @param sectionId the ID of the section to update.
     * @param expectedStart the new expected start time.
     * @param expectedEnd the new expected end time.
     * @throws IllegalArgumentException if either start or end time is null.
     */
    public void updateWeeklySchedule(String sectionId,
                                     LocalDateTime expectedStart,
                                     LocalDateTime expectedEnd) {
        if (expectedStart == null || expectedEnd == null) {
            throw new IllegalArgumentException("Schedule requires both start and end times");
        }
        
        Section section = requireSection(sectionId);
        Schedule schedule = section.getWeeklySchedule();
        
        if (schedule == null) {
            //create a new schedule if one doesn't exist
            schedule = new Schedule(expectedStart, expectedEnd);
            addScheduleIfMissing(schedule);
            section.setWeeklySchedule(schedule);
        } else {
            //update the existing schedule times
            schedule.setExpectedStart(expectedStart);
            schedule.setExpectedEnd(expectedEnd);
        }
        persistAll();
    }

    /**
     * retrieves a list of all existing Sections in the database.
     *
     * @return a list of Section objects.
     */
    public List<Section> getSections() {
        //return a copy to prevent external modification of the internal list
        return new ArrayList<>(db.getSections());
    }

    /**
     * retrieves all TimeSheet entries that are currently pending approval
     * for makeup requests.
     *
     * @return a filtered list of TimeSheetEntry objects.
     */
    public List<TimeSheetEntry> getPendingMakeupEntries() {
        return db.getTimeSheetEntries()
                .stream()
                //filter for entries explicitly marked as PENDING_APPROVAL
                .filter(entry -> entry.getStatus() == TimeSheetEntry.EntryStatus.PENDING_APPROVAL)
                .collect(Collectors.toList());
    }

    /**
     * updates the status of a TimeSheet entry (typically a makeup request).
     * if approved, it creates a new Session for the makeup class.
     *
     * @param entryId the ID of the TimeSheet entry to update.
     * @param approve true to approve, false to reject.
     * @param remarks any comments or remarks to add to the entry.
     */
    public void updateMakeupRequestStatus(String entryId, boolean approve, String remarks) {
        TimeSheetEntry entry = requireTimeSheetEntry(entryId);
        entry.setRemarks(remarks);
        
        if (approve) {
            //set entry status to APPROVED and mark it as a makeup session
            entry.setStatus(TimeSheetEntry.EntryStatus.APPROVED);
            entry.setMakeup(true);
            entry.setLeave(false); //ensure it's not marked as leave

            //create a new Session object for the approved makeup class
            Section section = requireSection(entry.getSectionId());
            Session session = new Session(
                    newIdentifier("makeup"), //generate a new unique ID for the session
                    deriveWeekNumber(entry.getStartTime()), //determine the week number
                    entry.getStartTime(),
                    entry.getEndTime(),
                    true //mark as a makeup session
            );
            
            //link the new session to the section and the database
            section.addSession(session);
            db.getSessions().add(session);
            entry.setSessionId(session.getSessionId()); //link the entry to the new session
        } else {
            //set entry status to REJECTED
            entry.setStatus(TimeSheetEntry.EntryStatus.REJECTED);
        }
        persistAll();
    }

    /**
     * utility method to check if a Section with the given ID already exists.
     *
     * @param sectionId the ID to check.
     * @return true if the section exists, false otherwise.
     */
    private boolean sectionExists(String sectionId) {
        return db.getSections()
                .stream()
                .anyMatch(section -> section.getSectionId().equalsIgnoreCase(sectionId));
    }

    /**
     * resolves a list of TA IDs to a list of unique TA objects.
     * non-existent TA IDs will cause an exception to be thrown by requireTA().
     * null or blank IDs are filtered out.
     *
     * @param taIds a list of String IDs for the TAs.
     * @return a list of resolved TA objects. returns empty list if taIds is null.
     */
    private List<TA> resolveTas(List<String> taIds) {
        if (taIds == null) {
            return new ArrayList<>();
        }
        return taIds.stream()
                //filter out any null or blank IDs in the list
                .filter(id -> id != null && !id.isBlank())
                //map each ID to a required TA object (throws if TA not found)
                .map(this::requireTA)
                //ensure only unique TAs are included
                .distinct()
                .collect(Collectors.toList());
    }
}