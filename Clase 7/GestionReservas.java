import java.util.ArrayList;

public interface GestionReservas {

    void agregarReserva(Reserva_Desafio_Clase_3 reserva)throws ReservaException;

    Reserva_Desafio_Clase_3 buscarPorCodigo(String codigo);

    ArrayList<Reserva_Desafio_Clase_3> obtenerReservas();
}
