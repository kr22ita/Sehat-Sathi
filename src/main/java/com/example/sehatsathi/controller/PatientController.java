package com.example.sehatsathi.controller;

import com.example.sehatsathi.model.Patient;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final Map<Long, Patient> store = new ConcurrentHashMap<>();

    @GetMapping
    public Collection<Patient> all() {
        return store.values();
    }

    @PostMapping
    public Patient add(@RequestBody Patient p) {
        if (p.getName() == null) p.setName("Unknown");
        store.put(p.getId(), p);
        return p;
    }
}
