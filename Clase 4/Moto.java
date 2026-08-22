public class Moto extends Vehiculo{

    //atributo especifico de esta clase
    private int cilindrada;


    public Moto(String marca, String modelo, int cilindrada) {
        //Super
        super(marca, modelo);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        //validamos la cilindrada
        //Operador ternario "String"
        if(cilindrada > 0) {
            this.cilindrada = cilindrada;
        }

    }

    @Override
    public void mostrarInformacion(){
        System.out.println("Moto");

        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Cilindrada: " + getCilindrada() + " cc");
        System.out.println("Velocidad: " + getVelocidad() + " km/h");
    }
}
