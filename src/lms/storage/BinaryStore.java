package lms.storage;

import java.io.*;
import java.util.List;

public class BinaryStore {

    // Make it generic so it accepts any Serializable type including lists
    public static <T extends Serializable> void save(T obj, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(obj);
            System.out.println("Saved to " + filename);
        } catch (IOException e) {
            System.err.println("Error saving to " + filename + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static <T> T load(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (T) in.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename + ". Returning null.");
            return null;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading from " + filename + ": " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
