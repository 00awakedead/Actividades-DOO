//si quiero implementar una interface implements + nombreInterface
public class PagoTarjeta implements MetodoPago {
    //atributos
    private double saldo;

    //Constructor
    public PagoTarjeta(double saldo) {
        this.saldo = saldo;
    }

    //Cumplo con el contrato
    //@override

    @Override
    public void pagar(double monto) {
        //Validar que el monto sea correcto
        if(monto <= 0){
            System.out.println("El monto debe ser mayor o igual a 0");
            return;
        }
        //Verifico que exista saldo suficiente para poder pagar
        if(monto > saldo){
            System.out.println("Saldo insuficiente "+ saldo);
        }
        //Validar la condicion positiva
        saldo -= monto;

        System.out.println("Pago con tarjeta realizado");
        System.out.println("Saldo restante: $" + saldo);

    }

    @Override
    public String obtenerNombre(){
        return "Pago con tarjeta";
    }
}
