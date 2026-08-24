public interface MetodoPago {
    //dentro de una interface creo metodos solamente:
    //tipoRetorno nombreMetodo(tipoDato siRecibeArgumento);

    //Todas las clases deben implementar este método
    void pagar(double monto);

    String obtenerNombre();
}