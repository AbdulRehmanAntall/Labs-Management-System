package lms.storage;

import lms.model.*;
import java.io.*;
import java.util.List;

public class BinaryStore {

    public static void saveSections(List<Section> sections, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(sections);
            System.out.println("Sections saved to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Section> loadSections(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Section>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
