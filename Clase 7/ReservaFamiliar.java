public class ReservaFamiliar extends Reserva{

    //Atributos específicos
    private static final int PECIO_NOCHE = 80000;
    private static final int EXTRA_PERSONA = 5000;

    //Constructor

    public ReservaFamiliar(String codigo, String nombreHuesped, String fechaIngreso, int noches, int cantidadPersonas) throws ReservaException {
        super(codigo, nombreHuesped, fechaIngreso, noches, cantidadPersonas);
    }

    @Override
    public String obtenerTipo(){
        return "Reserva Familiar";
    }

    @Override
    public int CalcularTotal(){
        return (PECIO_NOCHE * getNoches()) + (EXTRA_PERSONA * getCantidadPersonas());
    }
}