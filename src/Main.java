//declara una clase publica llamada main//
    public static void main(String[] args) {
        // Objetos declarados con tipo Vehiculo pero instanciados con constructores de clases hijas
        Vehiculo v1 = new Auto("Toyota", 2026, 190.0, 4);
        Vehiculo v2 = new Moto("Yamaha", 2023, 160.0, false);
        Vehiculo v3 = new Camion("Volvo", 2022, 120.0, 18.5);

        // Evidencia de herencia y encapsulamiento
        System.out.println("--- Datos heredados y encapsulamiento ---");
        v1.mostrarDatosBase();
        v1.setVelocidadMaxima(205.0);
        System.out.println("Nueva velocidad máxima del auto: " + v1.getVelocidadMaxima() + " km/h");

        // Arreglo de tipo padre para ejecutar el método polimórfico con un ciclo for
        Vehiculo[] flota = {v1, v2, v3};

        System.out.println("\n--- Polimorfismo en ciclo for ---");
        for (int i = 0; i < flota.length; i++) {
            flota[i].moverse();
        }
    }
