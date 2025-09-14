package com.example.sehatsathi.controller;

import com.example.sehatsathi.model.Doctor;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final Map<Long, Doctor> doctors = new ConcurrentHashMap<>();

    public DoctorController() {
        // Demo doctors
        Doctor d1 = new Doctor("Dr. Meera Sharma", "General Physician", "10 AM - 1 PM");
        Doctor d2 = new Doctor("Dr. Rakesh Kumar", "Orthopedic", "2 PM - 5 PM");
        doctors.put(d1.getId(), d1);
        doctors.put(d2.getId(), d2);
    }

    @GetMapping
    public Collection<Doctor> all() {
        return doctors.values();
    }

    @PostMapping
    public Doctor add(@RequestBody Doctor d) {
        doctors.put(d.getId(), d);
        return d;
    }
}
