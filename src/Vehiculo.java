// se declara la clase Vehiculo //
public class Vehiculo {
    //se declaran atributos dentro de la clase//
    public String marca;
    protected int año;
    private double velocidadMaxima;
   //se define el constructor d ela clase Vehiculo//
    public Vehiculo(String marca, int año, double velocidadMaxima) {
        //guarda el atributo del objeto//
        this.marca = marca;
        this.año = año;
        setVelocidadMaxima(velocidadMaxima);
    }
    //se define el metodo getter para poder consultar el valor de una variable, encapsulando los datos//
    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }
    //declara un metodo que permite asignar o modificar la velocidad maxima de un objeto//
    public void setVelocidadMaxima(double velocidadMaxima) {
       //se valida la velocidad maxima esperando un valor positivo y comprueba si el dato es recibido//
        if (velocidadMaxima > 0) {
            //si se cumple la condicion se guarda el valor en el atributo del objeto//
            this.velocidadMaxima = velocidadMaxima;
        } else {
            this.velocidadMaxima = 0;
        }
    }
    //define metodo llamado MostrarDatosBase//
    public void mostrarDatosBase() {
       //imprime texto//
        System.out.println("Marca: " + marca + " | Año: " + año + " | Vel. máx: " + velocidadMaxima + " km/h");
    }
    //define metodo llamado moverse//
    public void moverse() {
       //imprime texto//
        System.out.println("El vehículo se está desplazando.");
    }
}
