class BusBooking extends TravelBooking {

    private boolean acBus;

    public BusBooking(String passengerName, String source, String destination, double baseFare, boolean acBus) {
        super(passengerName, source, destination, baseFare);
        this.acBus = acBus;
    }

    public boolean getAcBus() {
        return acBus;
    }

    public void setAcBus(boolean acBus) {
        this.acBus = acBus;
    }

    @Override
    double calculateFare() {
        if (acBus)
            return baseFare + 80;
        else
            return baseFare;
    }

    @Override
    void reserveSeat() {
        System.out.println("Bus seat reserved.");
    }

    @Override
    public String toString() {
        return "BusBooking | " + super.toString() + " | AC Bus: " + acBus + " | Total Fare: " + calculateFare();
    }
}
