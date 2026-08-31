public class PagoTransferencia implements MetodoPago{
    private String banco;

    public PagoTransferencia(String banco) {
        this.banco = banco;
    }
    //@0verride = sobreescribir
    @Override
    public void pagar(double monto) {
        if(monto <= 0){
            System.out.println("El monto debe ser mayor o igual a 0");
            return;
        }
        //valido lo positivo
        System.out.println("Transferencia realizada");
        System.out.println("Banco del usuario: " + banco);
        System.out.println("Monto: $" + monto);
    }

    @Override
    public String obtenerNombre() {
        return "Pago con transferencia";
    }
}
