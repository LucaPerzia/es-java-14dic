package dic14;

public class Cinema {
	
	private int[][] posti; //= new int[3][100];

    private int[] contatori; //= new int[3];

    private int numeroSpettatori;
    
    public Cinema(int numeroSpettatori) {
        setNumeroSpettatori(numeroSpettatori);
    }

    public void setNumeroSpettatori(int numeroSpettatori) {
        this.numeroSpettatori = numeroSpettatori;
        posti = new int[3][];
        posti[0] = new int[(numeroSpettatori + 2) / 3];
        posti[1] = new int[(numeroSpettatori + 1) / 3];
        posti[2] = new int[numeroSpettatori / 3];
        contatori = new int[3];
    }
    
    // SETTER
    public void setPosto(int zona, int posizione, int numeroBiglietto) {
        posti[zona][posizione] = numeroBiglietto;
    }
    
 // GETTER
    public int getPosto(int zona, int posizione) {
        return posti[zona][posizione];
    }
 // SETTER
    public void setContatore(int zona, int valore) {
        contatori[zona] = valore;
    }

    // GETTER
    public int getContatore(int zona) {
        return contatori[zona];
    }
    public int getNumeroSpettatori() {
        return numeroSpettatori;
    }
    
    public void assegnaBiglietti() {

        for(int numeroBiglietto = 1; numeroBiglietto <= getNumeroSpettatori(); numeroBiglietto++) {

            int zona = (numeroBiglietto - 1) % 3;

            setPosto(zona, getContatore(zona), numeroBiglietto);

            setContatore(zona, getContatore(zona) + 1);
        }
    }
    public void stampaRiepilogo() {

        System.out.print("Zona sinistra: ");
        for (int i = 0; i < getContatore(1); i++) {
        	System.out.print(getPosto(1, i) + " ");
        }

        System.out.println();

        System.out.print("Zona centrale: ");
        for (int i = 0; i < getContatore(0); i++) {
        	System.out.print(getPosto(0, i) + " ");
        }

        System.out.println();

        System.out.print("Zona destra:   ");
        for (int i = 0; i < getContatore(2); i++) {
        	System.out.print(getPosto(2, i) + " ");
        }

        System.out.println();

        System.out.println("Posti assegnati a sinistra: " + getContatore(1));
        System.out.println("Posti assegnati al centro: " + getContatore(0));
        System.out.println("Posti assegnati a destra: " + getContatore(2));
        System.out.println("Totale spettatori: " + getNumeroSpettatori());
    }
}
