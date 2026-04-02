abstract class TravelBooking {

    protected String passengerName;
    protected String source;
    protected String destination;
    protected double baseFare;

    public TravelBooking(String passengerName, String source, String destination, double baseFare) {
        this.passengerName = passengerName;
        this.source = source;
        this.destination = destination;
        this.baseFare = baseFare;
    }
    // Abstract Method
    abstract double calculateFare();
    abstract void reserveSeat();

    // Concrete Method
    public void showRoute(){
        System.out.println(source + " " +destination);
    }

    public void printPassengerName(){
        System.out.println("Passenger:" + passengerName);
    }

    public final void bookingPolicy(){
        System.out.println("Booking Policy");
    }

    @Override
    public String toString(){
        return passengerName + " " + source + " " + destination + " " + baseFare;
    }

}