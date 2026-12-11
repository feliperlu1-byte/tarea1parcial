// se declara la clase Camiòn //
public class Camion extends Vehiculo {
    private double capacidadToneladas;

   // esta lìnea define el inicio del constructor //
    public Camion(String marca, int anio, double velocidadMaxima, double capacidadToneladas) {
        super(marca, anio, velocidadMaxima);
        this.capacidadToneladas = capacidadToneladas;
    }
    //se sobreescribe un metodo heredado//
    @Override
    //declara un metodo publico que ejecuta la acciòn y no devuelve ningun valor//
    public void moverse() {
       //imprime mensaje  de atributos del camiòn//
        System.out.println("El camión " + marca + " (" + año + ") transporta carga de hasta " + capacidadToneladas + " toneladas.");
    }
}
