/*Taking example of movie ticket booking small feature I have found out about the implementation
of manual rollback using try catch exception but it doesnt have any builtin methods to handle rollback
In future, it can be handled through jdbc and springboot java
 */

public class Rollback {
    public static void main(String[] args) {
        int availableSeat = 6;

        //Saving previous state as oldSeat
        int oldSeat = availableSeat;

        System.out.println("Initial Available Seats: " + availableSeat);
        try {
            //Booking a seat
            availableSeat--;

            System.out.println("Seat Reserved!");

            //orchestating a runtiem error to show rollback operation
            throw new RuntimeException("Payment failed!!!");
        } catch (Exception e) {
            //Rollback

            //Returning to previous consistent state
            availableSeat = oldSeat;

            System.out.println(e.getMessage());
            System.out.println("Booking roll back!");

            System.out.println("Available seats now: " + availableSeat);
        }
    }
}
