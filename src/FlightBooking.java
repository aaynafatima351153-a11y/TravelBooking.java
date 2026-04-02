class FlightBooking extends TravelBooking {

    private int extraBaggage;

    public FlightBooking(String passengerName, String source, String destination, double baseFare, int extraBaggage) {
        super(passengerName, source, destination, baseFare); // constructor chaining
        this.extraBaggage = extraBaggage;
    }

    public int getExtraBaggage() {
        return extraBaggage;
    }

    public void setExtraBaggage(int extraBaggage) {
        this.extraBaggage = extraBaggage;
    }

    @Override
    double calculateFare() {
        return baseFare + (extraBaggage * 50);
    }

    @Override
    void reserveSeat() {
        System.out.println("Flight seat reserved.");
    }

    @Override
    public String toString() {
        return "FlightBooking | " + super.toString() + " | Extra Baggage: " + extraBaggage + " | Total Fare: " + calculateFare();
    }
}

