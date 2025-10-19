package com.hospital.channelling;

public class Patient {
    private String name;
    private String mobile;
    private String email;
    private String city;
    private int age;
    private String medicalHistory;

    public Patient(String name, String mobile, String email, String city, int age, String medicalHistory) {
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.city = city;
        this.age = age;
        this.medicalHistory = medicalHistory;
    }

    public String getName() { return name; }
    public String getMobile() { return mobile; }
    public String getEmail() { return email; }
    public String getCity() { return city; }
    public int getAge() { return age; }
    public String getMedicalHistory() { return medicalHistory; }

    @Override
    public String toString() {
        return "Patient: " + name + " (" + age + " yrs, " + city + ")";
    }
}
