package com.hospital.channelling;

import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private String doctorId;
    private String name;
    private String specialization;
    private List<DoctorTimeSlot> availableSlots;
    private double consultationFee;

    public Doctor(String doctorId, String name, String specialization, double consultationFee) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.availableSlots = new ArrayList<>();
    }

    public void addSlot(DoctorTimeSlot slot) {
        availableSlots.add(slot);
    }

    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public double getConsultationFee() { return consultationFee; }
    public List<DoctorTimeSlot> getAvailableSlots() { return availableSlots; }

    @Override
    public String toString() {
        return "Dr. " + name + " [" + specialization + "] - Fee: " + consultationFee;
    }
}

