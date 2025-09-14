package com.example.sehatsathi.model;

public class Doctor {
    private static long counter = 1;
    private Long id;
    private String name;
    private String specialization;
    private String availability;

    public Doctor() { this.id = counter++; }

    public Doctor(String name, String specialization, String availability) {
        this.id = counter++;
        this.name = name;
        this.specialization = specialization;
        this.availability = availability;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }
}
