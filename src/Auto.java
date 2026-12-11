// se declara la clase Auto //
public class Auto extends Vehiculo {
    private int puertas;
//Se declara metodo constructor y tambien indica que puede ser llamado desde cualquier otra clase del programa//
    public Auto(String marca, int año, double velocidadMaxima, int puertas) {
        super(marca, año, velocidadMaxima);
        this.puertas = puertas;
    }

    //parte del encapsulamiento para no se modifiquen las variables//
    public int getPuertas() {
        return puertas;
    }

    //Indica al compilador que este metodo está sobrescribiendo otro con el mismo nombre y parámetros heredado//
    @Override
    public void moverse() {
        //imprime el resultado y pasa a la siguiente linea//
        System.out.println("El auto " + marca + " (" + año + ") avanza por carretera con " + puertas + " puertas.");
    }
}
