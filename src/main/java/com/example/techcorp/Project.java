package com.example.techcorp;

// Importy
import java.util.ArrayList;
import java.util.List;

// Klasa domenowa reprezentująca projekt realizowany przez firmę 
// Projekt posiada stan oraz zachowanie 
public class Project {
    private String name;
    private int requiredWork;
    private int progress;
    private List<Employee> team;

    // Konstruktor zapewnia poprawną inicjalizację obiektu
    public Project(String name, int requiredWork) {
        this.name = name;
        this.requiredWork = requiredWork;
        this.progress = 0;
        this.team = new ArrayList<>();
    }

    // Metoda biznesowa: przypisanie pracownika do zespołu projektowego
    public void addEmployee(Employee employee) {
        team.add(employee);
    }

    // Metoda: symulacja jednej tury pracy nad projektem
    public void workOneTurn() {
        for (Employee employee : team) {
            progress += employee.work();
        }
        if (progress > requiredWork) {
            progress = requiredWork;
        }
    }

    // Metoda warunkowa: sprawdza czy projekt spełnia kryterium ukończenia
    public boolean isFinished() {
        return progress >= requiredWork;
    }
    // Gettery
    public String getName() { return name; }
    public int getRequiredWork() { return requiredWork; }
    public int getProgress() { return progress; }
    public List<Employee> getTeam() { return team; }
}
