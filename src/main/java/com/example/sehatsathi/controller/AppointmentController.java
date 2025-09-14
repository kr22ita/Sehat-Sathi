package com.example.sehatsathi.controller;

import com.example.sehatsathi.model.Appointment;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final Map<Long, Appointment> appointments = new ConcurrentHashMap<>();

    @GetMapping
    public Collection<Appointment> all() {
        return appointments.values();
    }

    @PostMapping
    public Appointment add(@RequestBody Appointment a) {
        String status = null;
        if (status.equals("pending")) {
            a.setStatus("Pending");   // 👈 make sure new appointments are pending
        }
        appointments.put(a.getId(), a);
        return a;
    }


    @PutMapping("/{id}/status")
    public Appointment updateStatus(@PathVariable Long id, @RequestParam String status) {
        Appointment a = appointments.get(id);
        if (a != null) {
            a.setStatus(status);
            if ("Accepted".equalsIgnoreCase(status)) {
                // For demo: generate Jitsi video link
                String meetUrl = "https://meet.jit.si/sehatsathi-" + a.getId();
                a.setMeetingLink(meetUrl);
            }
        }
        return a;
    }


}
