import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("numero della camera: ");
        int nCamera = in.nextInt();

        CameraAlbergo ca = new CameraAlbergo(nCamera, 40, 75, 110);

        System.out.printf(ca.display());
        System.out.println("\ntipo di camera scelta: ");
        char tCamera = in.next().charAt(0);

        System.out.println("numeri di giorni di soggiorno: ");
        int nGiorni = in.nextInt();

        System.out.println("totale della prenotazione: " + ca.calcCosto(nGiorni, tCamera));

        in.close();
    }
}