//clase hija y que va a heredar

public class Auto extends Vehiculo {

    //Atributos propios de la clase
    private int cantidadPuertas;

    //Constructor
    public Auto(String marca, String modelo, int cantidadPuertas) {
        //super = ejecuta el constructor de la clase padre = Vehiculo
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(int cantidadPuertas) {
        //valido
        if(cantidadPuertas > 0){
            this.cantidadPuertas = cantidadPuertas;
        }
    }

    //mostrarInformacion()
    //sobreescribir un mètodo = override
    @Override
    public void mostrarInformacion(){
        //acá agregamos el contenido al método que viene vacío
        System.out.println("Vehiculo");

        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Cantidad Puertas: " + getCantidadPuertas());
        //mostramos la velocidad heredada
        System.out.println("Velocidad " + getVelocidad() + " km/h");
    }
}
