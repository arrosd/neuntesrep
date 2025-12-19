package h1;

public class H1_main {
	public static void main(String[] args) {
        PrioListe warteschlange = new PrioListe();

        Patient pA = new Patient("A", 1);
        Patient pB = new Patient("B", 10);
        Patient pC = new Patient("C", 5);

        warteschlange.addPatient(pA);
        warteschlange.addPatient(pB);
        warteschlange.addPatient(pC);

        warteschlange.printList(); 

        Patient pD = new Patient("D", 7);
        warteschlange.addPatient(pD);

        warteschlange.printList(); 

        System.out.println(warteschlange.getPosition(pD)); 

        Patient next = warteschlange.getNextPatient();
        System.out.println(next.name);
        
        
        warteschlange.printList();
	}

}
