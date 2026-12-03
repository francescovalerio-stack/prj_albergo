public class CameraAlbergo {

    private int numeroCamera;
    private double costoSingola;
    private double costoDoppia;
    private double costoTripla;

    public CameraAlbergo(int nC, double cS, double cD, double cT){
        numeroCamera = nC;
        costoSingola = cS;
        costoDoppia = cD;
        costoTripla = cT;

    }

    public String display(){
        String txt = "";

        txt += "numero camera: " + numeroCamera;
        txt += "\ncosto camera sngola: " + costoSingola;
        txt += "\ncosto camera doppia: " + costoDoppia;
        txt += "\ncosto camera tripla: " + costoTripla;

        return txt;
    }

    public int getNumeroCamera() {
        return numeroCamera;
    }

    public double getCostoSingola() {
        return costoSingola;
    }

    public double getCostoDoppia() {
        return costoDoppia;
    }

    public double getCostoTripla() {
        return costoTripla;
    }

    public double calcCosto(int nGiorni, char tCamera) {
        double totale;

        if (nGiorni <= 0) {
            totale = -1.0;
        } else {

            if (tCamera == 'S') {
                totale = costoSingola * nGiorni;
            } else {

                if (tCamera == 'D') {
                    totale = costoDoppia * nGiorni;
                } else {

                    totale = costoTripla * nGiorni;
                }
            }
        }

        if (nGiorni < 4) {
            totale = totale * 1.05;

        } else if (nGiorni > 10) {
            totale = totale * 0.9;

        }

        return totale;

    }

}
