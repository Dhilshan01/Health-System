package com.hospital.channelling;

public class DoctorTimeSlot {
    private String timeRange;
    private boolean booked;

    public DoctorTimeSlot(String timeRange) {
        this.timeRange = timeRange;
        this.booked = false;
    }

    public String getTimeRange() { return timeRange; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }

    @Override
    public String toString() {
        return timeRange + (booked ? " (Booked)" : " (Available)");
    }
}

