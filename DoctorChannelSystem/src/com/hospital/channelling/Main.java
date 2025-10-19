package com.hospital.channelling;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AppointmentSystem system = new AppointmentSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Doctor Channelling System ====");
            System.out.println("1. Register Patient");
            System.out.println("2. Register Doctor");
            System.out.println("3. Search Doctors");
            System.out.println("4. Book Appointment");
            System.out.println("5. View All Appointments");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Mobile: ");
                    String mobile = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter City: ");
                    String city = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Medical History: ");
                    String history = sc.nextLine();
                    system.registerPatient(new Patient(name, mobile, email, city, age, history));
                    break;

                case 2:
                    System.out.print("Enter Doctor ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();
                    System.out.print("Enter Consultation Fee: ");
                    double fee = sc.nextDouble(); sc.nextLine();
                    Doctor doctor = new Doctor(id, dname, spec, fee);

                    // Add sample slots
                    doctor.addSlot(new DoctorTimeSlot("10:00 - 10:30"));
                    doctor.addSlot(new DoctorTimeSlot("10:30 - 11:00"));
                    doctor.addSlot(new DoctorTimeSlot("11:00 - 11:30"));

                    system.registerDoctor(doctor);
                    break;

                case 3:
                    System.out.print("Enter Specialization to search: ");
                    String searchSpec = sc.nextLine();
                    system.searchDoctors(searchSpec);
                    break;

                case 4:
                    if (system.getPatients().isEmpty() || system.getDoctors().isEmpty()) {
                        System.out.println("⚠ Register at least one patient and one doctor first!");
                        break;
                    }

                    // Select Patient
                    System.out.println("Select Patient:");
                    for (int i = 0; i < system.getPatients().size(); i++) {
                        System.out.println((i + 1) + ". " + system.getPatients().get(i).getName());
                    }
                    int pIndex = sc.nextInt() - 1; sc.nextLine();
                    Patient patient = system.getPatients().get(pIndex);

                    // Select Doctor
                    System.out.println("Select Doctor:");
                    for (int i = 0; i < system.getDoctors().size(); i++) {
                        Doctor d = system.getDoctors().get(i);
                        System.out.println((i + 1) + ". " + d.getName() + " (" + d.getSpecialization() + ")");
                    }
                    int dIndex = sc.nextInt() - 1; sc.nextLine();
                    Doctor doctorSelected = system.getDoctors().get(dIndex);

                    // Select Slot
                    System.out.println("Available Slots:");
                    for (int i = 0; i < doctorSelected.getAvailableSlots().size(); i++) {
                        DoctorTimeSlot slot = doctorSelected.getAvailableSlots().get(i);
                        System.out.println((i + 1) + ". " + slot);
                    }
                    int sIndex = sc.nextInt() - 1; sc.nextLine();
                    DoctorTimeSlot slotSelected = doctorSelected.getAvailableSlots().get(sIndex);

                    // Book Appointment
                    system.bookAppointment(patient, doctorSelected, slotSelected);
                    break;

                case 5:
                    system.showAppointments();
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠ Invalid choice!");
            }
        }
    }
}
