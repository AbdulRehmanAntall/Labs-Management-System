package lms;

import lms.seed.SeedData;
import lms.testload.TestLoad;
public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Labs Management System...");
       // SeedData.initialize();
        TestLoad.main(args);
    }
}
