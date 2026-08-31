import java.util.Scanner;

public class Clase_5_Main {

    public static void main(String[] args) {
        //recibir datos user
        //Scanener = me permite recibir datos por consola
        Scanner teclado = new Scanner(System.in);

        //
        System.out.println("-- Sistema de pagos MACH --");
        System.out.println("1. Pagar con tarjeta");
        System.out.println("2. Pagar con transferencia");

        //Exceptions = manejar casos de error
        //try las opciones que puede fallar o el código a validar
        //catch = los tipos de errores
        //final = se ejecuta exista o no exista un error Siempre
        try {
            //
            System.out.println("selecciona una opcion: ");
            //Parsear = cambiar el tipo de dato

            int opcion = Integer.parseInt(teclado.nextLine());
            System.out.println("Ingrese el monto: $");
            //1000 1,000 1.000
            double monto = Double.parseDouble(teclado.nextLine().replace(",", "."));
            //LLamo a la interface y la almaceno en una variable
            MetodoPago metodoPago;
            if(opcion == 1) {
                metodoPago = new PagoTarjeta(150000);
            }else if(opcion == 2) {
                System.out.println("Ingrese el banco para pagar");
                String banco = teclado.nextLine();
                metodoPago = new PagoTransferencia(banco);
            }else {
                System.out.println("La opcion escogida no existe");
                return;
            }
            //Ejecutamos la operación correspondiente
            System.out.println("Método: " + metodoPago.obtenerNombre());
            metodoPago.pagar(monto);
            //catch = valido el tipo de error o excepción
        }catch (NumberFormatException e) {
            System.out.println("Debes ingresar un número");
        }finally {
            //debo cerrar Scanner
            teclado.close();
            System.out.println("Programa de pago finalizado sin errores o bugs o crash");
        }
    }
}
