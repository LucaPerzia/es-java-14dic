package dic14;

public class Cinema {
	
	private int[] posti; //= new int[3][100];

    private int[] contatori; //= new int[3];

    private int numeroSpettatori;
    
    public Cinema(int numeroSpettatori) {
        setNumeroSpettatori(numeroSpettatori);
    }

    public void setNumeroSpettatori(int numeroSpettatori) {
        this.numeroSpettatori = numeroSpettatori;
        posti = new int[numeroSpettatori];
        contatori = new int[3];
    }
    
    // SETTER POSTO
    public void setPosto(int posizione, int numeroBiglietto) {
        posti[posizione] = numeroBiglietto;
    }
    
 // GETTER POSTO
    public int getPosto(int posizione) {
        return posti[posizione];
    }
 // SETTER CONTATORE
    public void setContatore(int zona, int valore) {
        contatori[zona] = valore;
    }

    // GETTER CONTATORE
    public int getContatore(int zona) {
        return contatori[zona];
    }
    public int getNumeroSpettatori() {
        return numeroSpettatori;
    }
    
    public void assegnaBiglietti() {

    	   for (int numeroBiglietto = 1; numeroBiglietto <= getNumeroSpettatori(); numeroBiglietto++) {
    	        int zona = (numeroBiglietto - 1) % 3;
    	        setPosto(numeroBiglietto - 1, numeroBiglietto);
    	        setContatore(zona, getContatore(zona) + 1);
    	    }
    	}
    public void stampaRiepilogo() {

             System.out.print("Zona sinistra: ");

    	    for (int i = 1; i < getNumeroSpettatori(); i += 3) {
    	        System.out.print(getPosto(i) + " ");
    	    }

    	    System.out.println();

    	    System.out.print("Zona centrale: ");

    	    for (int i = 0; i < getNumeroSpettatori(); i += 3) {
    	        System.out.print(getPosto(i) + " ");
    	    }

    	    System.out.println();

    	    System.out.print("Zona destra:   ");

    	    for (int i = 2; i < getNumeroSpettatori(); i += 3) {
    	        System.out.print(getPosto(i) + " ");
    	    }

    	    System.out.println();

    	    System.out.println("Posti assegnati a sinistra: " + getContatore(1));
    	    System.out.println("Posti assegnati al centro: " + getContatore(0));
    	    System.out.println("Posti assegnati a destra: " + getContatore(2));

    	    System.out.println("Totale spettatori: " + getNumeroSpettatori());
    	}
}