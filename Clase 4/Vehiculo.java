public abstract class Vehiculo {

    //Atributos
    private String marca;
    private String modelo;
    private int velocidad;


    //Crear objetos
    //Bob el constructor
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        //Todo vehiculo comienza detenido
        this.velocidad = 0;

    }

    //Obtenedores = Get = getter

    //Seteadores = Set = setter


    //obteniendo la marca
    public String getMarca() {
        return marca;
    }

    //set = modificar la marca
    public void setMarca(String marcaRecibida) {
        //Validar que la marca no esté vacia o sea un dato = null
        if(marcaRecibida != null && !marcaRecibida.isBlank()){
            //actualizar el dato marca
            this.marca = marcaRecibida;
        }
    }
    //obtener el modelo
    public String getModelo() {
        return modelo;
    }

    //cambiar el modelo
    public void setModelo(String modeloRecibido) {
        //
        if(modeloRecibido != null && !modeloRecibido.isBlank()){
          //actualizar el dato modelo
          this.modelo = modeloRecibido;
        }
    }

    //Obtener velocidad
    public int getVelocidad() {
        return velocidad;
    }

    //Cambiar velocidad
    public void setVelocidad(int velocidadRecibida) {
        if(velocidadRecibida >= 0){
            this.velocidad = velocidadRecibida;
        }
    }

    //Método normalpara todos los vehiculos
    public void acelerar(int velocidadRecibida) {
        //validamos que la cantidad sea positiva
        if(velocidad > 0){
            //cambiar la velocidad
            setVelocidad(getVelocidad() + velocidadRecibida);
        }
    }


    //método normal detener el vehiculo
    public void detener(){
        //dejamos la velocidad en 0 y llamamos al setter
        setVelocidad(0);
    }

    //Obligatorio = abstracto
    public abstract void mostrarInformacion();

}
