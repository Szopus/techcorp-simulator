package com.example.techcorp;

public class Main {

    public static void main(String[] args) {
        Project mobileApp = new Project("Mobile App", 50);

        mobileApp.addWorker(new Developer("Anna", 9, 8_000));
        mobileApp.addWorker(new Tester("Piotr", 6, 6_500));
        mobileApp.addWorker(new Manager("Ewa", 7, 9_000));

        mobileApp.addWorker(new AutomatedTool("CI Pipeline", 5));
        mobileApp.addWorker(new FreelancerBot("Freelance AI", 4));

        mobileApp.start();

        System.out.println("=== PROJECT STARTED ===");
        System.out.println("Team size: " + mobileApp.getTeam().size());
        System.out.println();

        int turn = 1;
        while (!mobileApp.isFinished()) {
            System.out.println("--- TURN " + turn + " ---");
            mobileApp.workOneTurn();
            System.out.println("Progress: " + mobileApp.getProgress() + "/" + mobileApp.getRequiredWork());
            System.out.println("Status: " + mobileApp.getStatus());
            System.out.println();
            turn++;
        }

        System.out.println("=== PROJECT COMPLETED ===");
    }
}
