public class Demo {

        public static void main(String[] args) {

            // UPCASTING
            TravelBooking b1 = new FlightBooking("Aayna", " From:  Lahore",  "  To:  Karachi", 500, 2);
            TravelBooking b2 = new TrainBooking("Ali", " From:  Faisalabad", "  To:  Lahore", 200, true);
            TravelBooking b3 = new BusBooking("Hassan", " From:  Faisalabad", "  To:  Islamabad", 300, false);

            // ARRAY OF PARENT REFERENCES
            TravelBooking[] bookings = {b1, b2, b3};

            System.out.println("===== BEFORE MODIFICATION =====");

            for (TravelBooking b : bookings) {
                System.out.println();
                System.out.println(b);
            }

            // LOOP 1 (instanceof update)
            for (TravelBooking b : bookings) {

                if (b instanceof FlightBooking) {
                    ((FlightBooking) b).setExtraBaggage(5); // DOWNCASTING
                }

                if (b instanceof BusBooking) {
                    ((BusBooking) b).setAcBus(true);
                }
            }

            // LOOP 2 (instanceof + condition)
            for (TravelBooking b : bookings) {

                if (b instanceof TrainBooking && ((TrainBooking) b).getSleeperClass()) {
                    ((TrainBooking) b).setSleeperClass(false);
                }
            }

            System.out.println("\n===== AFTER MODIFICATION =====");

            for (TravelBooking b : bookings) {
                System.out.println();
                System.out.println(b);
            }

            System.out.println("\nTesting Final Method:");
            b1.bookingPolicy();
        }
    }
