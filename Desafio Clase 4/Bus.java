public class Bus extends Transporte {

    private int cantidadPasajeros;

    public Bus(String patente, double velocidad , int cantidadPasajeros) {
        super(patente, velocidad);
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public int getCantidadPasajeros() {
        return cantidadPasajeros;}

    public void setCantidadPasajeros(int cantidadPasajeros) {
        if (cantidadPasajeros < 0) {
            System.out.println("La cantidad de pasajeros no puede ser inferior a 0");
        } else{
            this.cantidadPasajeros = cantidadPasajeros;}

    }
    @Override
    public double calcularCostoViaje(){
        return 1000.0 + (cantidadPasajeros * 150.0);
    }
}
