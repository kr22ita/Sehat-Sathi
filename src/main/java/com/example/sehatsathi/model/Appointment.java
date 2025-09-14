package com.example.sehatsathi.model;

public class Appointment {
    private static long counter = 1;
    private Long id;
    private Long patientId;
    private Long doctorId;
    private String reason;
    private String status = "Pending";
    private String meetinglink;

    public Appointment() {
        this.id = counter++;
    }

    public Appointment(Long patientId, Long doctorId, String reason) {
        this.id = counter++;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.reason = reason;
        this.status = "Pending";
    }

    public Long getId() {
        return id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMeetingLink(String meetUrl) {
    }
//
//    public int getStatus() {
//    }
}

//    private String status = "Pending"; // Pending, Accepted, Rejected
//    private String meetingLink; // optional video call link
//
//    public String getStatus() { return status; }
//    public void setStatus(String status) { this.status = "Pending"; }
//
//    public String getMeetingLink() { return meetingLink; }
//    public void setMeetingLink(String meetingLink) { this.meetingLink = meetingLink; }
//
//}
