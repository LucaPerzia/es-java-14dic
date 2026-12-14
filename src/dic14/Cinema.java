package dic14;

public class Cinema {
	
	private int[][] posti = new int[3][100];

    private int[] contatori = new int[3];

    private int numeroSpettatori;

    public Cinema(int numeroSpettatori) {
        this.numeroSpettatori = numeroSpettatori;
    }
    public void assegnaBiglietti() {

        for (int numeroBiglietto = 1; numeroBiglietto <= numeroSpettatori; numeroBiglietto++) {

            int zona = (numeroBiglietto - 1) % 3;

            posti[zona][contatori[zona]] = numeroBiglietto;

            contatori[zona]++;
        }
    }
    public void stampaRiepilogo() {

        System.out.print("Zona sinistra: ");
        for (int i = 0; i < contatori[1]; i++) {
            System.out.print(posti[1][i] + " ");
        }

        System.out.println();

        System.out.print("Zona centrale: ");
        for (int i = 0; i < contatori[0]; i++) {
            System.out.print(posti[0][i] + " ");
        }

        System.out.println();

        System.out.print("Zona destra:   ");
        for (int i = 0; i < contatori[2]; i++) {
            System.out.print(posti[2][i] + " ");
        }

        System.out.println();

        System.out.println("Posti assegnati a sinistra: " + contatori[1]);
        System.out.println("Posti assegnati al centro: " + contatori[0]);
        System.out.println("Posti assegnati a destra: " + contatori[2]);
        System.out.println("Totale spettatori: " + numeroSpettatori);
    }
}
