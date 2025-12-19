package h2;

import java.util.ArrayList;

public class Bus {
	public ArrayList<Passenger> passengers;

    public Bus() {
        this.passengers = new ArrayList<Passenger>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);
            if (p.visited == p.planned) {
                passengers.remove(i);
                i--; 
            }
        }
    }

    public void nextStop(Passenger[] boarding) {
        for (Passenger p : passengers) {
            p.visited++;
        }

        exitBus();

        for (Passenger p : boarding) {
            passengers.add(p);
        }
    }

    public void nextStop() {
        for (Passenger p : passengers) {
            p.visited++;
        }
        exitBus();
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> schwarzfahrer = new ArrayList<Passenger>();
        
        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);
            if (!p.ticket) {
                schwarzfahrer.add(p);
                passengers.remove(i);
                i--;
            }
        }
        return schwarzfahrer;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);
            boolean shouldTransfer = false;
            
            for (String name : passengerNames) {
                if (p.name.equals(name)) {
                    shouldTransfer = true;
                    break;
                }
            }

            if (shouldTransfer) {
                otherBus.enterBus(p);
                passengers.remove(i);
                i--; 
            }
        }
    }
    
    public void printPassengers() {
        System.out.println(passengers);
    }
}

	