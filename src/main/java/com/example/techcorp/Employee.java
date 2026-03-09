package com.example.techcorp;

// Klasa domenowa reprezentująca pracownika firmy
// Posiada stan (pola) oraz zachowanie (metody)
public class Employee {
    // Pola prywatne
    private String name;
    private int skill;
    private double salary;

    // Konstruktor zapewnia poprawną inicjalizację obiektu 
    // Słowo kluczowe this odnosi się do pól obiektu
    public Employee(String name, int skill, double salary) {
        this.name = name;
        this.skill = skill;
        this.salary = salary;
    }

    // Metoda: definiuje zachowanie obiektu 
    // Zwraca ilość punktów pracy wykonanych w jednej turze 
    public int work() {
        return skill;
    }

    // Gettery
    public String getName() { return name; }
    public int getSkill() { return skill; }
    public double getSalary() { return salary; }
}
