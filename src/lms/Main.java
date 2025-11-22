package lms;

import lms.model.*;
import lms.seed.SeedData;
import lms.service.AcademicOfficerService;
import lms.service.AttendantService;
import lms.service.HODReportService;
import lms.service.InstructorService;
import lms.storage.BinaryStore;
import lms.storage.Database;
import lms.util.ConsoleTableFormatter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class Main {
    private static Set<String> missingFiles = new HashSet<>();
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter INPUT_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private static final AcademicOfficerService academicOfficerService = new AcademicOfficerService();
    private static final AttendantService attendantService = new AttendantService();
    private static final InstructorService instructorService = new InstructorService();
    private static final HODReportService hodReportService = new HODReportService();

    public static void main(String[] args) {
        bootstrapData();
        new Main().run();
    }

    private static void bootstrapData() {
    Database db = Database.getInstance();
    missingFiles.clear(); // reset the tracker

    // Try loading all collections
    loadCollection("buildings.bin", db::setBuildings);
    loadCollection("rooms.bin", db::setRooms);
    loadCollection("instructors.bin", db::setInstructors);
    loadCollection("tas.bin", db::setTas);
    loadCollection("courses.bin", db::setCourses);
    loadCollection("sections.bin", db::setSections);
    loadCollection("sessions.bin", db::setSessions);
    loadCollection("aos.bin", db::setAcademicOfficers);
    loadCollection("hods.bin", db::setHods);
    loadCollection("schedules.bin", db::setSchedules);
    loadCollection("timesheets.bin", db::setTimeSheetEntries);

    // Check if ALL empty (first run)
    boolean allEmpty =
            db.getBuildings().isEmpty() &&
            db.getRooms().isEmpty() &&
            db.getInstructors().isEmpty() &&
            db.getTas().isEmpty() &&
            db.getCourses().isEmpty() &&
            db.getSections().isEmpty() &&
            db.getSessions().isEmpty() &&
            db.getAcademicOfficers().isEmpty() &&
            db.getHods().isEmpty() &&
            db.getSchedules().isEmpty() &&
            db.getTimeSheetEntries().isEmpty();

    if (allEmpty) {
        System.out.println("First run → seeding entire database...");
        SeedData.seedDatabase(db);
        persistAll(db);
        return;
    }

    // PARTIAL SEED CASE
    if (!missingFiles.isEmpty()) {
        System.out.println("Partial data missing, seeding only missing files: " + missingFiles);

        for (String file : missingFiles) {
            switch (file) {
                case "buildings.bin": db.setBuildings(SeedData.seedBuildings()); break;
                case "rooms.bin": db.setRooms(SeedData.seedRooms(db.getBuildings())); break;
                case "instructors.bin": db.setInstructors(SeedData.seedInstructors()); break;
                case "tas.bin": db.setTas(SeedData.seedTAs()); break;
                case "courses.bin": db.setCourses(SeedData.seedCourses()); break;
                case "sections.bin": db.setSections(SeedData.seedSections(db.getCourses(), db.getInstructors(), db.getTas(), db.getRooms(), db.getSchedules())); break;
                case "sessions.bin": db.setSessions(SeedData.seedSessions(db.getSections())); break;
                case "aos.bin": db.setAcademicOfficers(SeedData.seedAOs()); break;
                case "hods.bin": db.setHods(SeedData.seedHODs()); break;
                case "schedules.bin": db.setSchedules(SeedData.seedSchedules()); break;
                case "timesheets.bin": db.setTimeSheetEntries(SeedData.seedTimeSheetEntries(db.getSections())); break;
            }
        }

        // Save only missing data
        persistMissing(db);
    }
}
private static void persistMissing(Database db) {
    if (missingFiles.contains("buildings.bin"))
        BinaryStore.save((Serializable) db.getBuildings(), "buildings.bin");
    if (missingFiles.contains("rooms.bin"))
        BinaryStore.save((Serializable) db.getRooms(), "rooms.bin");
    if (missingFiles.contains("instructors.bin"))
        BinaryStore.save((Serializable) db.getInstructors(), "instructors.bin");
    if (missingFiles.contains("tas.bin"))
        BinaryStore.save((Serializable) db.getTas(), "tas.bin");
    if (missingFiles.contains("courses.bin"))
        BinaryStore.save((Serializable) db.getCourses(), "courses.bin");
    if (missingFiles.contains("sections.bin"))
        BinaryStore.save((Serializable) db.getSections(), "sections.bin");
    if (missingFiles.contains("sessions.bin"))
        BinaryStore.save((Serializable) db.getSessions(), "sessions.bin");
    if (missingFiles.contains("aos.bin"))
        BinaryStore.save((Serializable) db.getAcademicOfficers(), "aos.bin");
    if (missingFiles.contains("hods.bin"))
        BinaryStore.save((Serializable) db.getHods(), "hods.bin");
    if (missingFiles.contains("schedules.bin"))
        BinaryStore.save((Serializable) db.getSchedules(), "schedules.bin");
    if (missingFiles.contains("timesheets.bin"))
        BinaryStore.save((Serializable) db.getTimeSheetEntries(), "timesheets.bin");
}

    private static <T> void loadCollection(String file, Consumer<List<T>> consumer) {
        List<T> data = BinaryStore.load(file);
        if (data != null) {
            consumer.accept(data);
        }
        else{
            missingFiles.add(file);
        }
    }

    private static void persistAll(Database db) {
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

    private void run() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Labs Management System ===");
            System.out.println("1. Academic Officer");
            System.out.println("2. Attendant");
            System.out.println("3. Instructor");
            System.out.println("4. HOD");
            System.out.println("0. Exit");
            int choice = readInt("Select role");
            try {
                switch (choice) {
                    case 1 -> handleAcademicOfficerMenu();
                    case 2 -> handleAttendantMenu();
                    case 3 -> handleInstructorMenu();
                    case 4 -> handleHodMenu();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid role. Try again.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Operation failed: " + ex.getMessage());
            }
        }
        System.out.println("Exiting LMS. Goodbye!");
    }

    private void handleAcademicOfficerMenu() {
        boolean stay = true;
        while (stay) {
            System.out.println("\n--- Academic Officer Menu ---");
            System.out.println("1. Create Section");
            System.out.println("2. Edit Section");
            System.out.println("3. Assign Instructor");
            System.out.println("4. Assign TAs");
            System.out.println("5. Assign Room/Building");
            System.out.println("6. Update Weekly Schedule");
            System.out.println("7. View Sections");
            System.out.println("8. Review Makeup Requests");
            System.out.println("0. Back");
            int choice = readInt("Choose option");
            try {
                switch (choice) {
                    case 1 -> createSectionFlow();
                    case 2 -> editSectionFlow();
                    case 3 -> assignInstructorFlow();
                    case 4 -> assignTasFlow();
                    case 5 -> assignRoomFlow();
                    case 6 -> updateWeeklyScheduleFlow();
                    case 7 -> displaySections(Database.getInstance().getSections());
                    case 8 -> reviewMakeupRequests();
                    case 0 -> stay = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Action failed: " + ex.getMessage());
            }
        }
    }

    private void createSectionFlow() {
        Database db = Database.getInstance();
        System.out.println("Available Courses: " + db.getCourses());
        String sectionId = readLine("Enter Section ID");
        String courseCode = readLine("Enter Course Code");
        System.out.println("Available Instructors: " + db.getInstructors());
        String instructorId = readLine("Enter Instructor ID");
        System.out.println("Available TAs: " + db.getTas());
        List<String> taIds = readListOptional("Enter TA IDs (comma separated)");
        System.out.println("Available Rooms: " + db.getRooms());
        String roomId = readLine("Enter Room ID");
        LocalDateTime start = readDateTime("Expected start (yyyy-MM-dd HH:mm)");
        LocalDateTime end = readDateTime("Expected end (yyyy-MM-dd HH:mm)");
        Section section = academicOfficerService.createSection(sectionId, courseCode, instructorId, taIds, roomId, start, end);
        System.out.println("Created section: " + section.getSectionId());
    }

    private void editSectionFlow() {
        String sectionId = readLine("Enter Section ID to edit");
        String courseCode = readLineOptional("Enter new Course Code (leave blank to keep)");
        String instructorId = readLineOptional("Enter new Instructor ID (leave blank to keep)");
        List<String> taIds = readListOptional("Enter TA IDs (comma separated, leave blank to keep)");
        String roomId = readLineOptional("Enter new Room ID (leave blank to keep)");
        LocalDateTime start = readDateTimeOptional("New expected start (blank to skip)");
        LocalDateTime end = readDateTimeOptional("New expected end (blank to skip)");
        academicOfficerService.updateSection(sectionId, courseCode, instructorId, taIds, roomId, start, end);
        System.out.println("Section updated.");
    }

    private void assignInstructorFlow() {
        String sectionId = readLine("Section ID");
        System.out.println("Available Instructors: " + Database.getInstance().getInstructors());
        String instructorId = readLine("Instructor ID");
        academicOfficerService.assignInstructor(sectionId, instructorId);
        System.out.println("Instructor assigned.");
    }

    private void assignTasFlow() {
        String sectionId = readLine("Section ID");
        System.out.println("Available TAs: " + Database.getInstance().getTas());
        List<String> taIds = readList("TA IDs (comma separated)");
        academicOfficerService.assignTAs(sectionId, taIds);
        System.out.println("TAs assigned.");
    }

    private void assignRoomFlow() {
        String sectionId = readLine("Section ID");
        String buildingId = readLine("Building ID");
        String roomId = readLine("Room ID");
        academicOfficerService.assignRoomInBuilding(sectionId, buildingId, roomId);
        System.out.println("Room assigned.");
    }

    private void updateWeeklyScheduleFlow() {
        String sectionId = readLine("Section ID");
        LocalDateTime start = readDateTime("Expected start (yyyy-MM-dd HH:mm)");
        LocalDateTime end = readDateTime("Expected end (yyyy-MM-dd HH:mm)");
        academicOfficerService.updateWeeklySchedule(sectionId, start, end);
        System.out.println("Schedule updated.");
    }

    private void reviewMakeupRequests() {
        List<TimeSheetEntry> pending = academicOfficerService.getPendingMakeupEntries();
        if (pending.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }
        List<String> headers = List.of("EntryId", "Section", "Start", "End", "Requested By", "Remarks");
        List<List<String>> rows = pending.stream()
                .map(entry -> List.of(
                        entry.getEntryId(),
                        entry.getSectionId(),
                        formatDate(entry.getStartTime()),
                        formatDate(entry.getEndTime()),
                        entry.getRequestedBy(),
                        entry.getRemarks() != null ? entry.getRemarks() : ""))
                .collect(Collectors.toList());
        ConsoleTableFormatter.printTable("Pending Makeup Requests", headers, rows);
        if (readYesNo("Process a request now? (y/n)")) {
            String entryId = readLine("Enter Entry ID");
            boolean approve = readYesNo("Approve? (y/n)");
            String remarks = readLineOptional("Remarks (optional)");
            academicOfficerService.updateMakeupRequestStatus(entryId, approve, remarks);
            System.out.println("Request updated.");
        }
    }

    private void handleAttendantMenu() {
        boolean stay = true;
        while (stay) {
            System.out.println("\n--- Attendant Menu ---");
            System.out.println("1. View Sections for Building");
            System.out.println("2. Record Actual Session Times");
            System.out.println("3. Add Makeup Session");
            System.out.println("0. Back");
            int choice = readInt("Choose option");
            try {
                switch (choice) {
                    case 1 -> viewSectionsForBuilding();
                    case 2 -> recordActualSessionFlow();
                    case 3 -> addMakeupSessionFlow();
                    case 0 -> stay = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Action failed: " + ex.getMessage());
            }
        }
    }

    private void viewSectionsForBuilding() {
        System.out.println("Buildings: " + Database.getInstance().getBuildings());
        String buildingId = readLine("Enter Building ID");
        List<Section> sections = attendantService.getSectionsForBuilding(buildingId);
        displaySections(sections);
    }

    private void recordActualSessionFlow() {
        String sectionId = readLine("Section ID");
        int week = readInt("Week Number");
        LocalDateTime start = readDateTime("Actual start (yyyy-MM-dd HH:mm)");
        LocalDateTime end = readDateTime("Actual end (yyyy-MM-dd HH:mm)");
        attendantService.recordActualTimes(sectionId, week, start, end);
        System.out.println("Session saved.");
    }

    private void addMakeupSessionFlow() {
        String sectionId = readLine("Section ID");
        LocalDateTime start = readDateTime("Makeup start (yyyy-MM-dd HH:mm)");
        LocalDateTime end = readDateTime("Makeup end (yyyy-MM-dd HH:mm)");
        String remarks = readLineOptional("Remarks");
        attendantService.addMakeupSession(sectionId, start, end, remarks);
        System.out.println("Makeup session recorded.");
    }

    private void handleInstructorMenu() {
        String instructorId = selectInstructor();
        if (instructorId == null) {
            return;
        }
        boolean stay = true;
        while (stay) {
            System.out.println("\n--- Instructor Menu (" + instructorId + ") ---");
            System.out.println("1. View Assigned Sections");
            System.out.println("2. Submit Makeup Request");
            System.out.println("3. View My Requests");
            System.out.println("0. Back");
            int choice = readInt("Choose option");
            try {
                switch (choice) {
                    case 1 -> displaySections(instructorService.getSectionsForInstructor(instructorId));
                    case 2 -> submitMakeupRequestFlow(instructorId);
                    case 3 -> displayRequests(instructorId);
                    case 0 -> stay = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Action failed: " + ex.getMessage());
            }
        }
    }

    private void submitMakeupRequestFlow(String instructorId) {
        String sectionId = readLine("Section ID");
        LocalDateTime start = readDateTime("Requested start (yyyy-MM-dd HH:mm)");
        LocalDateTime end = readDateTime("Requested end (yyyy-MM-dd HH:mm)");
        String remarks = readLineOptional("Remarks");
        TimeSheetEntry entry = instructorService.submitMakeupRequest(instructorId, sectionId, start, end, remarks);
        System.out.println("Request submitted with ID: " + entry.getEntryId());
    }

    private void displayRequests(String instructorId) {
        List<TimeSheetEntry> entries = instructorService.getRequestsForInstructor(instructorId);
        if (entries.isEmpty()) {
            System.out.println("No requests found.");
            return;
        }
        List<String> headers = List.of("EntryId", "Section", "Start", "End", "Status", "Remarks");
        List<List<String>> rows = entries.stream()
                .map(entry -> List.of(
                        entry.getEntryId(),
                        entry.getSectionId(),
                        formatDate(entry.getStartTime()),
                        formatDate(entry.getEndTime()),
                        entry.getStatus().name(),
                        entry.getRemarks() != null ? entry.getRemarks() : ""))
                .collect(Collectors.toList());
        ConsoleTableFormatter.printTable("My Makeup Requests", headers, rows);
    }

    private void handleHodMenu() {
        boolean stay = true;
        while (stay) {
            System.out.println("\n--- HOD Menu ---");
            System.out.println("1. Weekly Lab Schedule Report");
            System.out.println("2. Weekly Filled TimeSheet Report");
            System.out.println("3. Semester TimeSheet Report (by Section)");
            System.out.println("0. Back");
            int choice = readInt("Choose option");
            switch (choice) {
                case 1 -> {
                    boolean export = askExport();
                    hodReportService.printWeeklyScheduleReport(export, promptFilePath(export));
                }
                case 2 -> {
                    boolean export = askExport();
                    hodReportService.printWeeklyFilledTimeSheetReport(export, promptFilePath(export));
                }
                case 3 -> {
                    String sectionId = readLine("Enter Section ID");
                    boolean export = askExport();
                    String filePath = promptFilePath(export);
                    hodReportService.printSemesterTimeSheetForSection(sectionId, export, filePath);
                }
                case 0 -> stay = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private boolean askExport() {
        return readYesNo("Export to CSV? (y/n)");
    }

    private String promptFilePath(boolean export) {
        return export ? readLine("Enter CSV file path") : null;
    }

    private void displaySections(List<Section> sections) {
        if (sections == null || sections.isEmpty()) {
            System.out.println("No sections available.");
            return;
        }
        List<String> headers = List.of("Section", "Course", "Instructor","TAs", "Room", "Weekly Schedule");
        List<List<String>> rows = sections.stream()
                .map(section -> List.of(
                        section.getSectionId(),
                        section.getCourse() != null ? section.getCourse().getCourseCode() : "-",
                        section.getInstructor() != null ? section.getInstructor().getName() : "-",
                        section.getTaList() != null && !section.getTaList().isEmpty()
                                ? section.getTaList().stream()
                                    .map(TA::getName)
                                    .collect(Collectors.joining(", "))
                                : "-",
                        section.getRoom() != null ? section.getRoom().toString() : "-",
                        section.getWeeklySchedule() != null ? section.getWeeklySchedule().toString() : "-"))
                .collect(Collectors.toList());
        ConsoleTableFormatter.printTable("Sections", headers, rows);
    }

    private String selectInstructor() {
        List<Instructor> instructors = Database.getInstance().getInstructors();
        if (instructors.isEmpty()) {
            System.out.println("No instructors available.");
            return null;
        }
        System.out.println("Available Instructors:");
        instructors.forEach(inst -> System.out.println(inst.getInstructorId() + " - " + inst.getName()));
        while (true) {
            String id = readLine("Enter Instructor ID (or 'exit' to go back)");
            if ("exit".equalsIgnoreCase(id)) {
                return null;
            }
            boolean exists = instructors.stream()
                    .anyMatch(inst -> inst.getInstructorId().equalsIgnoreCase(id));
            if (exists) {
                return id;
            }
            System.out.println("Invalid ID. Try again.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                String line = SCANNER.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    private static LocalDateTime readDateTime(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                String input = SCANNER.nextLine();
                return LocalDateTime.parse(input.trim(), INPUT_FORMAT);
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid format. Use yyyy-MM-dd HH:mm");
            }
        }
    }

    private static LocalDateTime readDateTimeOptional(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = SCANNER.nextLine();
            if (input == null || input.isBlank()) {
                return null;
            }
            try {
                return LocalDateTime.parse(input.trim(), INPUT_FORMAT);
            } catch (DateTimeParseException ex) {
                System.out.println("Invalid format. Use yyyy-MM-dd HH:mm");
            }
        }
    }

    private static String readLine(String prompt) {
        return readLine(prompt, false);
    }

    private static String readLineOptional(String prompt) {
        return readLine(prompt, true);
    }

    private static String readLine(String prompt, boolean allowEmpty) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = SCANNER.nextLine();
            String trimmed = input != null ? input.trim() : "";
            if (allowEmpty) {
                return trimmed.isEmpty() ? null : trimmed;
            }
            if (!trimmed.isEmpty()) {
                return trimmed;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static List<String> readList(String prompt) {
        return readList(prompt, false);
    }

    private static List<String> readListOptional(String prompt) {
        return readList(prompt, true);
    }

    private static List<String> readList(String prompt, boolean allowEmpty) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = SCANNER.nextLine();
            if ((input == null || input.isBlank()) && allowEmpty) {
                return null;
            }
            if (input != null && !input.isBlank()) {
                String[] parts = input.split(",");
                List<String> values = new ArrayList<>();
                for (String part : parts) {
                    if (!part.isBlank()) {
                        values.add(part.trim());
                    }
                }
                if (!values.isEmpty()) {
                    return values;
                }
            }
            if (allowEmpty) {
                return null;
            }
            System.out.println("Provide at least one value.");
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String input = SCANNER.nextLine();
            if ("y".equalsIgnoreCase(input) || "yes".equalsIgnoreCase(input)) {
                return true;
            }
            if ("n".equalsIgnoreCase(input) || "no".equalsIgnoreCase(input)) {
                return false;
            }
            System.out.println("Enter y/n.");
        }
    }

    private static String formatDate(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(INPUT_FORMAT) : "-";
    }
}
