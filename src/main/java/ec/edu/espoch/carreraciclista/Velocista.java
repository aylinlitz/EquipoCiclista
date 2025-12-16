package ec.edu.espoch.carreraciclista;

public class Velocista extends Ciclista {

    private double potenciaPromedio;  
    private double velocidadSprint;   

    public Velocista(int identificador, String nombre, double potenciaPromedio, double velocidadSprint) {
        super(identificador, nombre);
        this.potenciaPromedio = potenciaPromedio;
        this.velocidadSprint = velocidadSprint;
    }

    public double getPotenciaPromedio() {
        return potenciaPromedio;
    }

    public void setPotenciaPromedio(double potenciaPromedio) {
        this.potenciaPromedio = potenciaPromedio;
    }

    public double getVelocidadSprint() {
        return velocidadSprint;
    }

    public void setVelocidadSprint(double velocidadSprint) {
        this.velocidadSprint = velocidadSprint;
    }

    @Override
    public void imprimirDatos() {
        super.imprimirDatos();
        System.out.println("Potencia promedio: " + potenciaPromedio);
        System.out.println("Velocidad sprint: " + velocidadSprint);
        System.out.println(imprimirTipo());
    }

    @Override
    public String imprimirTipo() {
        return "Es un velocista";
    }
}