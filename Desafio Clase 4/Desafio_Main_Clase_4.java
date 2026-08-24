public class Desafio_Main_Clase_4  {

    public static void main(String[] args) {

        Bus bus = new Bus("AB123CD", 60.0,30);
        Taxi taxi = new Taxi("XY987ZT", 80.0,5.5);

        bus.setVelocidad(70.0);
        bus.setCantidadPasajeros(45);

        taxi.setVelocidad(85.0);
        taxi.setDistanciaKm(12.3);


        System.out.println("---- DATOS BUS ----");
        System.out.println("Patente: " + bus.getPatente());
        System.out.println("Velocidad: " + bus.getVelocidad() + " km/h");
        System.out.println("Cantidad de Pasajeros: " + bus.getCantidadPasajeros());
        System.out.println("Costo del Viaje: $" + bus.calcularCostoViaje());

        System.out.println("---- DATOS TAXI ----");
        System.out.println("Patente: " + taxi.getPatente());
        System.out.println("Velocidad: " + taxi.getVelocidad() +  " km/h");
        System.out.println("Distancia Km: " + taxi.getDistanciaKm());
        System.out.println("Costo del Viaje: $" + taxi.calcularCostoViaje());
    }

}
