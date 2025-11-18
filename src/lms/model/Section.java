package lms.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Section implements Serializable {
    private String sectionId;
    private Course course;
    private Instructor instructor;
    private List<TA> taList;
    private Room room;
    private Schedule weeklySchedule;
    private List<Session> sessions;

    public Section(String sectionId, Course course, Instructor instructor,
                   List<TA> taList, Room room, Schedule weeklySchedule) {
        this.sectionId = sectionId;
        this.course = course;
        this.instructor = instructor;
        this.taList = (taList != null) ? taList : new ArrayList<>();
        this.room = room;
        this.weeklySchedule = weeklySchedule;
        this.sessions = new ArrayList<>();
    }

    public String getSectionId() { return sectionId; }
    public Course getCourse() { return course; }
    public Instructor getInstructor() { return instructor; }
    public List<TA> getTaList() { return taList; }
    public Room getRoom() { return room; }
    public Schedule getWeeklySchedule() { return weeklySchedule; }
    public List<Session> getSessions() { return sessions; }

    public void setCourse(Course course) { this.course = course; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }
    public void setTaList(List<TA> taList) { this.taList = taList; }
    public void setRoom(Room room) { this.room = room; }
    public void setWeeklySchedule(Schedule weeklySchedule) { this.weeklySchedule = weeklySchedule; }

    public void addSession(Session session) { this.sessions.add(session); }

    @Override
    public String toString() {
        return "Section{" +
                "sectionId='" + sectionId + '\'' +
                ", course=" + course +
                ", instructor=" + instructor +
                ", taList=" + taList +
                ", room=" + room +
                ", weeklySchedule=" + weeklySchedule +
                ", sessions=" + sessions +
                '}';
    }
}
