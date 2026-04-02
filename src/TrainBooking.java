public class TrainBooking extends TravelBooking {

    private boolean sleeperClass;

    public TrainBooking(String passengerName, String source, String destination, double baseFare, boolean sleeperClass) {
        super(passengerName, source, destination, baseFare);
        this.sleeperClass = sleeperClass;
    }

    public boolean getSleeperClass() {
        return sleeperClass;
    }

    public void setSleeperClass(boolean sleeperClass) {
        this.sleeperClass = sleeperClass;
    }

    @Override
    double calculateFare() {
        if (sleeperClass)
            return baseFare + 100;
        else
            return baseFare;
        }

    @Override
    void reserveSeat(){
            System.out.println("Train Reserved Seat");
        }

    @Override
    public String toString(){
            return "TrainBooking | " + super.toString() + " | Sleeper:" + sleeperClass +" | Total Fare:" +calculateFare();
        }

}
