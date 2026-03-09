package com.example.techcorp;

public class Main {
    public static void main(String[] args) {
        // Tworzymy firmę
        Company company = new Company("TechCorp", 50000);

        // Tworzymy pracowników 
        Employee anna = new Employee("Anna", 8, 7000);
        Employee piotr = new Employee("Piotr", 6, 6500);
        Employee ewa = new Employee("Ewa", 5, 6000);

        // Zatrudniamy ich w firmie
        company.hire(anna);
        company.hire(piotr);
        company.hire(ewa);

        // Tworzymy PIERWSZY projekt 
        Project project1 = new Project("Mobile App", 50);
        project1.addEmployee(anna);
        project1.addEmployee(ewa);

        // Tworzymy DRUGI projekt 
        Project project2 = new Project("Website", 20);
        project2.addEmployee(piotr);

        // Dodajemy oba projekty do firmy
        company.startProject(project1);
        company.startProject(project2);

        // Stan początkowy
        System.out.println("Stan początkowy:");
        company.showStatus();

        // SYMULACJA Z PĘTLĄ 
        int turns = 0;
        int maxTurns = 100; 

        System.out.println("\n=== ROZPOCZĘCIE SYMULACJI ===");
        
        while (!project1.isFinished() && turns < maxTurns) {
            turns++;
            project1.workOneTurn();
            project2.workOneTurn();
            
            System.out.println("\n--- Tura " + turns + " ---");
            company.showStatus();
        }

        // Podsumowanie
        System.out.println("\n=== KONIEC SYMULACJI ===");
        System.out.println("Projekt '" + project1.getName() + "' zakończył się po " + turns + " turach.");
        System.out.println("Finalny postęp: " + project1.getProgress() + "/" + project1.getRequiredWork());
    }
}
