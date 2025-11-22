package lms.service;

import lms.model.Section;
import lms.model.TimeSheetEntry;
import lms.model.TA;
import lms.util.ConsoleTableFormatter;
import lms.util.CsvExporter;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HODReportService extends BaseService {

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // Default CSV file name
    private static final String CSV_FILE_NAME = "report.csv";

    public void printWeeklyScheduleReport(boolean exportCsv) {
        List<String> headers = List.of("Section", "Course", "Instructor", "Room", "TAs", "Weekly Schedule");
        List<List<String>> rows = db.getSections()
                .stream()
                .sorted(Comparator.comparing(Section::getSectionId))
                .map(section -> List.of(
                        section.getSectionId(),
                        section.getCourse() != null ? section.getCourse().getCourseCode() : "N/A",
                        section.getInstructor() != null ? section.getInstructor().getName() : "N/A",
                        section.getRoom() != null ? section.getRoom().toString() : "N/A",
                        section.getTaList() != null && !section.getTaList().isEmpty()
                                ? section.getTaList().stream().map(TA::getName).collect(Collectors.joining("; "))
                                : "None",
                        section.getWeeklySchedule() != null
                                ? section.getWeeklySchedule().toString()
                                : "Not Scheduled"
                ))
                .collect(Collectors.toList());

        ConsoleTableFormatter.printTable("Weekly Lab Schedule Report", headers, rows);

        if (exportCsv) {
            CsvExporter.export(CSV_FILE_NAME, headers, rows);
        }
    }

    public void printWeeklyFilledTimeSheetReport(boolean exportCsv) {
        List<TimeSheetEntry> approvedEntries = db.getTimeSheetEntries()
                .stream()
                .filter(entry -> entry.getStatus() == TimeSheetEntry.EntryStatus.APPROVED)
                .collect(Collectors.toList());

        Map<Integer, List<TimeSheetEntry>> grouped = approvedEntries
                .stream()
                .collect(Collectors.groupingBy(TimeSheetEntry::getWeekNumber));

        List<String> headers = List.of("Week", "Section", "Session", "Start", "End",
                "Hours", "Makeup", "Leave", "Status");
        List<List<String>> rows = new ArrayList<>();
        grouped.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> entry.getValue()
                        .stream()
                        .sorted(Comparator.comparing(TimeSheetEntry::getStartTime,
                                Comparator.nullsLast(Comparator.naturalOrder())))
                        .forEach(ts -> rows.add(List.of(
                                String.valueOf(entry.getKey()),
                                ts.getSectionId(),
                                ts.getSessionId() != null ? ts.getSessionId() : "-",
                                formatDate(ts.getStartTime()),
                                formatDate(ts.getEndTime()),
                                formatHours(ts.getDurationMinutes()),
                                ts.isMakeup() ? "Yes" : "No",
                                ts.isLeave() ? "Yes" : "No",
                                ts.getStatus().name()
                        ))));

        ConsoleTableFormatter.printTable("Weekly Filled TimeSheet Report", headers, rows);

        if (exportCsv) {
            CsvExporter.export(CSV_FILE_NAME, headers, rows);
        }
    }

    public void printSemesterTimeSheetForSection(String sectionId, boolean exportCsv) {
        Section section = requireSection(sectionId);
        List<TimeSheetEntry> sectionEntries = db.getTimeSheetEntries()
                .stream()
                .filter(entry -> section.getSectionId().equalsIgnoreCase(entry.getSectionId()))
                .sorted(Comparator.comparing(TimeSheetEntry::getStartTime,
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .collect(Collectors.toList());

        List<String> headers = List.of("Section", "Week", "Session", "Start", "End",
                "Hours", "Makeup", "Leave", "Status", "Remarks");
        List<List<String>> rows = new ArrayList<>();
        long totalMinutes = 0;
        for (TimeSheetEntry entry : sectionEntries) {
            totalMinutes += entry.getDurationMinutes();
            rows.add(List.of(
                    entry.getSectionId(),
                    String.valueOf(entry.getWeekNumber()),
                    entry.getSessionId() != null ? entry.getSessionId() : "-",
                    formatDate(entry.getStartTime()),
                    formatDate(entry.getEndTime()),
                    formatHours(entry.getDurationMinutes()),
                    entry.isMakeup() ? "Yes" : "No",
                    entry.isLeave() ? "Yes" : "No",
                    entry.getStatus().name(),
                    entry.getRemarks() != null ? entry.getRemarks() : ""
            ));
        }

        rows.add(List.of(
                section.getSectionId(),
                "-",
                "-",
                "-",
                "-",
                formatHours(totalMinutes),
                "-",
                "-",
                "TOTAL",
                "Cumulative hours"
        ));

        ConsoleTableFormatter.printTable(
                "Semester TimeSheet Report - Section " + section.getSectionId(),
                headers,
                rows);

        if (exportCsv) {
            CsvExporter.export(CSV_FILE_NAME, headers, rows);
        }
    }

    private String formatDate(java.time.LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(DATE_TIME_FORMATTER) : "-";
    }

    private String formatHours(long minutes) {
        double hours = minutes / 60.0;
        return String.format("%.2f", hours);
    }
}
