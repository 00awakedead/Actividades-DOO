public class Taxi extends Transporte{

    private double distanciaKm;

    public Taxi(String patente, double velocidad, double distanciaKm) {
        super(patente, velocidad);
        this.distanciaKm = distanciaKm;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    @Override
    public double calcularCostoViaje() {
        return 500.0 + (distanciaKm * 800.0);
    }
}
