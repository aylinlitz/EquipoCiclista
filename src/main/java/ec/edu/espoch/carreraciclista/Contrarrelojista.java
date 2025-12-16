package ec.edu.espoch.carreraciclista;

public class Contrarrelojista extends Ciclista {

    private double velocidadMaxima; 

    public Contrarrelojista(int identificador, String nombre, double velocidadMaxima) {
        super(identificador, nombre);
        this.velocidadMaxima = velocidadMaxima;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(double velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    @Override
    public void imprimirDatos() {
        super.imprimirDatos();
        System.out.println("Velocidad maxima: " + velocidadMaxima);
        System.out.println(imprimirTipo());
    }

    @Override
    public String imprimirTipo() {
        return "Es un contrarrelojista";
    }
}