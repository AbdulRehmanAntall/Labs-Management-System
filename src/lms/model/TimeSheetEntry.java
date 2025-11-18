package lms.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.Duration;

public class TimeSheetEntry implements Serializable {

    public enum EntryStatus {
        SCHEDULED,
        PENDING_APPROVAL,
        APPROVED,
        REJECTED
    }

    private String entryId;
    private String sectionId;
    private String sessionId;
    private int weekNumber;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean makeup;
    private boolean leave;
    private EntryStatus status;
    private String requestedBy;
    private String remarks;

    public TimeSheetEntry(String entryId,
                          String sectionId,
                          String sessionId,
                          int weekNumber,
                          LocalDateTime startTime,
                          LocalDateTime endTime,
                          boolean makeup,
                          boolean leave,
                          EntryStatus status,
                          String requestedBy,
                          String remarks) {
        this.entryId = entryId;
        this.sectionId = sectionId;
        this.sessionId = sessionId;
        this.weekNumber = weekNumber;
        this.startTime = startTime;
        this.endTime = endTime;
        this.makeup = makeup;
        this.leave = leave;
        this.status = status != null ? status : EntryStatus.SCHEDULED;
        this.requestedBy = requestedBy;
        this.remarks = remarks;
    }

    public String getEntryId() {
        return entryId;
    }

    public String getSectionId() {
        return sectionId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public int getWeekNumber() {
        return weekNumber;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public boolean isMakeup() {
        return makeup;
    }

    public void setMakeup(boolean makeup) {
        this.makeup = makeup;
    }

    public boolean isLeave() {
        return leave;
    }

    public void setLeave(boolean leave) {
        this.leave = leave;
    }

    public EntryStatus getStatus() {
        return status;
    }

    public void setStatus(EntryStatus status) {
        this.status = status;
    }

    public String getRequestedBy() {
        return requestedBy;
    }

    public void setRequestedBy(String requestedBy) {
        this.requestedBy = requestedBy;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public long getDurationMinutes() {
        if (startTime == null || endTime == null) {
            return 0;
        }
        return Duration.between(startTime, endTime).toMinutes();
    }

    @Override
    public String toString() {
        return "TimeSheetEntry{" +
                "entryId='" + entryId + '\'' +
                ", sectionId='" + sectionId + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", weekNumber=" + weekNumber +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", makeup=" + makeup +
                ", leave=" + leave +
                ", status=" + status +
                ", requestedBy='" + requestedBy + '\'' +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}