package com.example.sehatsathi.model;

public class Patient {
    private static long counter = 1;
    private Long id;
    private String name;
    private int age;
    private String symptoms;

    public Patient() { this.id = counter++; }

    public Patient(String name, int age, String symptoms) {
        this.id = counter++;
        this.name = name;
        this.age = age;
        this.symptoms = symptoms;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }
}
