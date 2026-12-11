// se declara la clase Moto //
public class Moto extends Vehiculo {
   //desclara una variable privada tipo booleano//
    private boolean tieneSidecar;

    //se declara constructor de la subclase moto, proveniente d ela herencia//
    public Moto(String marca, int anio, double velocidadMaxima, boolean tieneSidecar) {
        super(marca, anio, velocidadMaxima);
        this.tieneSidecar = tieneSidecar;
    }
    //indica al compilador que ya existe un metodo y que lo esta sobreescribiendo a otro que ya existe en una clase padre//
    @Override
    //define metodo llamado moverse//
    public void moverse() {
        //imprime los atributos del objeto//
        System.out.println("La moto " + marca + " (" + año + ") circula ágilmente entre el tráfico.");
    }
}