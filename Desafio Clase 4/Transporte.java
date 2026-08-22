public abstract class Transporte {

    private String patente;
    private double velocidad;

    public Transporte(String patente, double velocidad) {
        this.patente = patente;
        setVelocidad(velocidad);
    }

    public  String getPatente() {
        return patente;}

    public void setPatente(String patenteRecibida) {
        if(patenteRecibida != null && !patenteRecibida.isBlank()){
        this.patente = patenteRecibida;}
    }

    public double getVelocidad() {
        return velocidad;}

    public void setVelocidad(double velocidadrecibida) {
        if(velocidadrecibida < 0) {
            System.out.println("La velocidad no puede ser inferior a 0");
            this.velocidad = 0;
        } else{
            this.velocidad = velocidadrecibida;}
    }

    public abstract double calcularCostoViaje();

}
