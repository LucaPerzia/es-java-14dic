package dic14;

import java.util.Scanner;

public class CinemaTest {

	public static void main(String[] args) {
		  Scanner input = new Scanner(System.in);
		  
		    System.out.print("Inserisci il numero di spettatori:");
	        System.out.println();
	        int spettatori = input.nextInt();
	        if (spettatori > 0) {

	            int nonAmmessi = 0;

	            if (spettatori > 300) {
	                nonAmmessi = spettatori - 300;
	                spettatori = 300;
	            }

	            Cinema cinema = new Cinema(spettatori);

	            cinema.assegnaBiglietti();

	            cinema.stampaRiepilogo();

	            System.out.println("Spettatori non ammessi: " + nonAmmessi);

	        } else {
	            System.out.println("Numero di spettatori non valido!");
	        } 
	        input.close();
	    }
}
