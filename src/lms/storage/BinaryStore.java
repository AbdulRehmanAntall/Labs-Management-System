package lms.storage;

import lms.model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BinaryStore {

    // Save methods
    public static void saveInstructors(List<Instructor> list, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
            System.out.println("Instructors saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving instructors to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveTAs(List<TA> list, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
            System.out.println("TAs saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving TAs to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveBuildings(List<Building> list, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
            System.out.println("Buildings saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving buildings to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveRooms(List<Room> list, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
            System.out.println("Rooms saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving rooms to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveAttendants(List<Attendant> list, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
            System.out.println("Attendants saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving attendants to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveCourses(List<Course> list, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
            System.out.println("Courses saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving courses to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveSections(List<Section> sections, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(sections);
            System.out.println("Sections saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving sections to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveTimeSheetEntries(List<TimeSheetEntry> list, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(list);
            System.out.println("TimeSheetEntries saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving timesheet entries to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Load methods
    public static List<Instructor> loadInstructors(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Instructor>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning empty list.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading instructors from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static List<TA> loadTAs(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<TA>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning empty list.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading TAs from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static List<Building> loadBuildings(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Building>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning empty list.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading buildings from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static List<Room> loadRooms(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Room>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning empty list.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading rooms from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static List<Attendant> loadAttendants(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Attendant>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning empty list.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading attendants from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static List<Course> loadCourses(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Course>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning empty list.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading courses from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static List<Section> loadSections(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Section>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning empty list.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading sections from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static List<TimeSheetEntry> loadTimeSheetEntries(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<TimeSheetEntry>) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning empty list.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading timesheet entries from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
