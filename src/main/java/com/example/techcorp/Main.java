package com.example.techcorp;

public class Main {

    public static void main(String[] args) {
        Company company = new Company("TechCorp", 50_000);

        Employee anna = new Developer("Anna", 9, 8_000);
        Employee piotr = new Tester("Piotr", 6, 6_500);
        Employee ewa = new Manager("Ewa", 7, 9_000);

        company.hire(anna);
        company.hire(piotr);
        company.hire(ewa);

        Project mobileApp = new Project("Mobile App", 30);
        mobileApp.addEmployee(anna);
        mobileApp.addEmployee(piotr);
        mobileApp.addEmployee(ewa);

        company.startProject(mobileApp);

        System.out.println("=== INITIAL STATE ===");
        company.showStatus();

        // 1. Start projektu
        mobileApp.start();

        // 2. Pierwsza tura pracy
        System.out.println("\n--- TURN 1 ---");
        mobileApp.workOneTurn();
        company.showStatus();

        // 3. Wstrzymanie projektu (Ćwiczenie 1 + 4)
        System.out.println("\n--- PUTTING ON HOLD ---");
        mobileApp.putOnHold();
        company.showStatus();

        // 4. Próba pracy podczas wstrzymania (nic nie powinno się zmienić)
        System.out.println("\n--- TURN 2 (ON HOLD) ---");
        mobileApp.workOneTurn();
        company.showStatus();

        // 5. Wznowienie projektu (Ćwiczenie 2 + 4)
        System.out.println("\n--- RESUMING ---");
        mobileApp.resume();
        company.showStatus();

        // 6. Kontynuacja pracy aż do zakończenia
        int turn = 3;
        while (!mobileApp.isFinished()) {
            System.out.println("\n--- TURN " + turn + " ---");
            mobileApp.workOneTurn();
            company.showStatus();
            turn++;
        }

        System.out.println("\nProject '" + mobileApp.getName() + "' completed.");
    }
}
