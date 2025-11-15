package com.unemployed.mutuc;

public class PassengerSeat {
    private final AirlineSeat seatModel;
    private final String passengerType;
    private final double price;

    public PassengerSeat(AirlineSeat seatModel, String passengerType, double price) {
        this.seatModel = seatModel;
        this.passengerType = passengerType;
        this.price = price;
    }

    public AirlineSeat getSeatModel() { return seatModel; }
    public String getPassengerType() { return passengerType; }
    public double getPrice() { return price; }
}

