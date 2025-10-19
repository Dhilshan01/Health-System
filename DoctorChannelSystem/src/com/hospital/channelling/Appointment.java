package com.hospital.channelling;

public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private DoctorTimeSlot slot;

    public Appointment(Patient patient, Doctor doctor, DoctorTimeSlot slot) {
        this.patient = patient;
        this.doctor = doctor;
        this.slot = slot;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public DoctorTimeSlot getSlot() { return slot; }

    @Override
    public String toString() {
        return "Appointment: " + patient.getName() + " with Dr. " + doctor.getName() +
                " at " + slot.getTimeRange();
    }
}

