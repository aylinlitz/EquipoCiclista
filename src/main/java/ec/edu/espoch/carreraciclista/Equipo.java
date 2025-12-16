package ec.edu.espoch.carreraciclista;

import java.util.ArrayList;

public class Equipo {

    private String nombre;
    private String pais;
    private ArrayList<Ciclista> ciclistas;

    private static int totalTiempo = 0;

    public Equipo(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        this.ciclistas = new ArrayList<>();
    }

    protected String getNombre() {
        return nombre;
    }

    protected void setNombre(String nombre) {
        this.nombre = nombre;
    }

    protected String getPais() {
        return pais;
    }

    protected void setPais(String pais) {
        this.pais = pais;
    }

    protected static int getTotalTiempo() {
        return totalTiempo;
    }

    protected void anadirCiclista(Ciclista ciclista) {
        ciclistas.add(ciclista);
    }

    protected void listarNombresCiclistas() {
        System.out.println("Lista de ciclistas del equipo");
        for (Ciclista c : ciclistas) {
            System.out.println(c.getNombre());
        }
    }

    protected void calcularTotalTiempo() {
        int suma = 0;
        for (Ciclista c : ciclistas) {
            suma += c.getTiempoAcumulado();
        }
        totalTiempo = suma;
    }

    protected void imprimirDatosEquipo() {
        System.out.println("Nombre del equipo: " + nombre);
        System.out.println("Pais: " + pais);
        System.out.println("Total tiempo del equipo: " + totalTiempo);
    }

    protected void buscarCiclistaPorIdentificador(int id) {
        for (Ciclista c : ciclistas) {
            if (c.getIdentificador() == id) {
                System.out.println("Ciclista encontrado");
                c.imprimirDatos();
                return;
            }
        }
        System.out.println("No existe un ciclista con el identificador: " + id);
    }
}