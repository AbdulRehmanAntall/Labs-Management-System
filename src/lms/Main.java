package lms;

import lms.seed.SeedData;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Labs Management System...");
        SeedData.seed(); // populate initial data
        System.out.println("Day 1 setup complete.");
    }
}
