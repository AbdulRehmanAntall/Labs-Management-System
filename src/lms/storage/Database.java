package lms.storage;

import lms.model.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Database implements Serializable {
    // Singleton instance
    private static Database instance;

    // Entities
    private List<Course> courses;
    private List<Section> sections;
    private List<Instructor> instructors;
    private List<TA> tas;
    private List<Room> rooms;
    private List<Building> buildings;
    private List<AcademicOfficer> academicOfficers;
    private List<HOD> hods;
    private List<Session> sessions;
    private List<TimeSheetEntry> timeSheetEntries;
    private List<Schedule> schedules;

    // Private constructor
    private Database() {
        courses = new ArrayList<>();
        sections = new ArrayList<>();
        instructors = new ArrayList<>();
        tas = new ArrayList<>();
        rooms = new ArrayList<>();
        buildings = new ArrayList<>();
        academicOfficers = new ArrayList<>();
        hods = new ArrayList<>();
        sessions = new ArrayList<>();
        timeSheetEntries = new ArrayList<>();
        schedules = new ArrayList<>();
    }

    // Singleton getter
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    // Getters and setters for all lists
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }

    public List<Section> getSections() { return sections; }
    public void setSections(List<Section> sections) { this.sections = sections; }

    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }

    public List<TA> getTas() { return tas; }
    public void setTas(List<TA> tas) { this.tas = tas; }

    public List<Room> getRooms() { return rooms; }
    public void setRooms(List<Room> rooms) { this.rooms = rooms; }

    public List<Building> getBuildings() { return buildings; }
    public void setBuildings(List<Building> buildings) { this.buildings = buildings; }

    public List<AcademicOfficer> getAcademicOfficers() { return academicOfficers; }
    public void setAcademicOfficers(List<AcademicOfficer> academicOfficers) { this.academicOfficers = academicOfficers; }

    public List<HOD> getHods() { return hods; }
    public void setHods(List<HOD> hods) { this.hods = hods; }

    public List<Session> getSessions() { return sessions; }
    public void setSessions(List<Session> sessions) { this.sessions = sessions; }

    public List<TimeSheetEntry> getTimeSheetEntries() { return timeSheetEntries; }
    public void setTimeSheetEntries(List<TimeSheetEntry> timeSheetEntries) { this.timeSheetEntries = timeSheetEntries; }

    public List<Schedule> getSchedules() { return schedules; }
    public void setSchedules(List<Schedule> schedules) { this.schedules = schedules; }
}
