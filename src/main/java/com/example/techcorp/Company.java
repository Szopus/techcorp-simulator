package com.example.techcorp;

// Importy kolekcji potrzebne do przechowywania list pracowników i projektów
import java.util.ArrayList;
import java.util.List;

// Klasa domenowa reprezentująca firmę
// Pełni rolę kontenera agregującego pracowników i projekty
public class Company {
    // Pola prywatne
    private String name;
    private double cash;
    // Agregacja: firma "posiada" listę pracowników i projektów
    private List<Employee> employees;
    private List<Project> projects;

    // Konstruktor zapewnia poprawną inicjalizację obiektu
    public Company(String name, double cash) {
        this.name = name;
        this.cash = cash;
        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    // Metoda biznesowa: zatrudnianie pracownika
    public void hire(Employee employee) {
        employees.add(employee);
    }

    // Metoda biznesowa: rozpoczęcie nowego projektu przez firmę
    public void startProject(Project project) {
        projects.add(project);
    }

    // Metoda pomocnicza do wyświetlania stanu firmy w konsoli
    public void showStatus() {
        System.out.println("=== COMPANY STATUS ===");
        System.out.println(" Name: " + name);
        System.out.println(" Cash: " + cash);
        System.out.println(" Employees: " + employees.size());
        System.out.println(" Projects: " + projects.size());

        // Iteracja po wszystkich projektach i wyświetlenie ich postępów
        for (Project project : projects) {
            System.out.println(
                " Project: " + project.getName() +
                ", progress: " + project.getProgress() + "/" + project.getRequiredWork() +
                ", finished: " + project.isFinished()
            );
        }
    }

    // Gettery pozwalają na odczyt stanu obiektu z zewnątrz
    public String getName() { return name; }
    public double getCash() { return cash; }
    public List<Employee> getEmployees() { return employees; }
    public List<Project> getProjects() { return projects; }
}
