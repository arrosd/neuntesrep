package h2;
import java.util.ArrayList;


public class H2_main {
	public static void main(String[] args) {
        Bus busA = new Bus();
        Bus busB = new Bus();

        Passenger anna = new Passenger("Anna", 2, true);
        Passenger ben = new Passenger("Ben", 5, true);
        Passenger clara = new Passenger("Clara", 3, false); 

        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        System.out.println("Bus A Start:");
        busA.printPassengers();

        String[] umsteigerNamen = {"Anna", "Clara"};
        busA.transferPassengers(busB, umsteigerNamen);

        System.out.println("Nach Transfer:");
        System.out.print("Bus A: ");
        busA.printPassengers();
        System.out.print("Bus B: ");
        busB.printPassengers();

        System.out.println("Bus B faehrt eine Station:");
        busB.nextStop();
        busB.printPassengers();

        System.out.println("Kontrolle im Bus B (Clara hat kein Ticket):");
        ArrayList<Passenger> rausgeworfen = busB.findPassengersWithoutTickets();
        System.out.println("Rausgeworfen: " + rausgeworfen);
        System.out.print("Bus B nach Kontrolle: ");
        busB.printPassengers();
    }

}
