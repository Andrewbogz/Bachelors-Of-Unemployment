package com.unemployed.mutuc;

public class AirlineSeat {
    private final String seatNumber;
    private final String seatClass;
    private boolean booked;

    public AirlineSeat(String seatNumber, String seatClass, boolean booked) {
        this.seatNumber = seatNumber;
        this.seatClass = seatClass;
        this.booked = booked;
    }

    public String getSeatNumber() { return seatNumber; }
    public String getSeatClass() { return seatClass; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
}
