package h1;

import java.util.ArrayList;

public class PrioListe {
	private ArrayList<Patient> myList;

    public PrioListe() {
        this.myList = new ArrayList<Patient>();
    }

    public void addPatient(Patient p) {
        if (myList.isEmpty()) {
            myList.add(p);
            return;
        }

        boolean added = false;
        for (int i = 0; i < myList.size(); i++) {
            if (p.prio < myList.get(i).prio) {
                myList.add(i, p);
                added = true;
                break;
            }
        }

        if (!added) {
            myList.add(p);
        }
    }

    public Patient getNextPatient() {
        if (myList.isEmpty()) {
            return null;
        }
        return myList.remove(0);
    }

    public int getPosition(Patient p) {
        for (int i = 0; i < myList.size(); i++) {
            if (myList.get(i) == p) {
                return i;
            }
        }
        return -1;
    }
    
    public void printList() {
        System.out.println(myList);
    }
    

}
