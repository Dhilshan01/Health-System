package com.hospital.channelling;

import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;      // ✅ Import List
import java.util.ArrayList; // ✅ Import ArrayList

public class AppointmentSystem {
    List<Patient> patients;
    List<Doctor> doctors;
    List<Appointment> appointments;

    public AppointmentSystem() {
        patients = new ArrayList<>();
        doctors = new ArrayList<>();
        appointments = new ArrayList<>();
        loadAppointmentsFromFile();  // ✅ load saved appointments when program starts
    }

    // ================= SAVE TO FILE =================
    private void saveAppointmentToFile(Appointment appointment) {
        try (FileWriter writer = new FileWriter("appointments.txt", true)) {
            writer.write(appointment.getPatient().getName() + "," +
                         appointment.getDoctor().getName() + "," +
                         appointment.getSlot().getTimeRange() + "\n");
        } catch (IOException e) {
            System.out.println("❌ Error saving appointment: " + e.getMessage());
        }
    }

    // ================= LOAD FROM FILE =================
    private void loadAppointmentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("appointments.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    System.out.println("📂 Loaded: " + parts[0] + " with Dr. " + parts[1] + " at " + parts[2]);
                }
            }
        } catch (IOException e) {
            System.out.println("ℹ No previous appointments found. Starting fresh...");
        }
    }

    // ============= BOOK APPOINTMENT =============
    public void bookAppointment(Patient patient, Doctor doctor, DoctorTimeSlot slot) {
        if (!slot.isBooked()) {
            slot.setBooked(true);
            Appointment appointment = new Appointment(patient, doctor, slot);
            appointments.add(appointment);

            saveAppointmentToFile(appointment); // ✅ save each booking

            System.out.println("✅ Appointment booked! Notification sent to " + patient.getName());
        } else {
            System.out.println("⚠ Slot already booked!");
        }
    }

    // ================= PATIENT REGISTRATION =================
    public void registerPatient(Patient patient) {
        patients.add(patient);
        System.out.println("✅ Patient registered: " + patient.getName());
    }

    // ================= DOCTOR REGISTRATION =================
    public void registerDoctor(Doctor doctor) {
        doctors.add(doctor);
        System.out.println("✅ Doctor registered: " + doctor.getName());
    }

    // ================= SEARCH DOCTORS =================
    public void searchDoctors(String specialization) {
        System.out.println("🔎 Searching doctors for specialization: " + specialization);
        for (Doctor d : doctors) {
            if (d.getSpecialization().equalsIgnoreCase(specialization)) {
                System.out.println(d);
            }
        }
    }

    // ================= SHOW APPOINTMENTS =================
    public void showAppointments() {
        System.out.println("📅 All Scheduled Appointments:");
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }

    // ================= GETTERS =================
    public List<Patient> getPatients() {
        return patients;
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }
}
