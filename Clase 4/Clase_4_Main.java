public class Clase_4_Main {

    public static void main(String[] args) {

        System.out.println("--- SISTEMA DE VEHICULOS ---");

        //crear objetos

        Auto auto = new Auto("Toyota", "supra", 4);

        Moto moto = new Moto("Kawasaki", "Ninja", 1000);

        auto.mostrarInformacion();
        moto.mostrarInformacion();

        //Aceleramos los vehiculos
        auto.acelerar(100);
        moto.acelerar(150);

        System.out.println("Velocidad Toyota Supra: " + auto.getVelocidad() + " Km/h");
        System.out.println("Velocidad Kawasaki Ninja: " + moto.getVelocidad() + " Km/h");

        //Modificar la marca
        auto.setMarca("BMW");
        auto.setCantidadPuertas(5);
        auto.setModelo("M3");

        moto.setMarca("Yamaha");
        moto.setModelo("R1");
        moto.setCilindrada(1500);

        moto.setVelocidad(-100);

        //
        System.out.println("Velocidad de la moto erronea " + moto.getVelocidad() + " Km/h");

        //Mostramos los datos actualizados
        auto.mostrarInformacion();
        moto.mostrarInformacion();

        System.out.println("Detener los vehiculos");

        auto.detener();
        moto.detener();

        System.out.println("Auto " + auto.getVelocidad() + " Km/h");
        System.out.println("Moto " + moto.getVelocidad() + " Km/h");
    }
}
