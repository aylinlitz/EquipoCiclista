package ec.edu.espoch.carreraciclista;

import java.util.List;

public class CarreraCiclista {


    public static void main(String[] args) {
      
        Equipo equipo = new Equipo("Team Andino", "Ecuador");
        
        CiclistaDAO ciclistaDAO = new CiclistaDAOImpl();

        Velocista v1 = new Velocista(1, "Juan Perez", 500.0, 70.0);
        v1.setTiempoAcumulado(120);

        Escalador e1 = new Escalador(2, "Luis Gomez", 3.5f, 28.0f);
        e1.setTiempoAcumulado(140);

        Contrarrelojista c1 = new Contrarrelojista(3, "Carlos Diaz", 55.0);
        c1.setTiempoAcumulado(110);

        equipo.anadirCiclista(v1);
        equipo.anadirCiclista(e1);
        equipo.anadirCiclista(c1);

        ciclistaDAO.guardar(v1);
        ciclistaDAO.guardar(e1);
        ciclistaDAO.guardar(c1);

        equipo.listarNombresCiclistas();

        equipo.calcularTotalTiempo();
        equipo.imprimirDatosEquipo();

        equipo.buscarCiclistaPorIdentificador(2);   
        equipo.buscarCiclistaPorIdentificador(99);  

        List<Ciclista> lista = ciclistaDAO.listar();
        for (Ciclista c : lista) {
            System.out.println("\n---");
            c.imprimirDatos();
        }
      
        Ciclista buscado = ciclistaDAO.buscarPorId(3);
        if (buscado != null) {
            buscado.imprimirDatos();
        } else {
            System.out.println("No existe ciclista con ese ID");
        }
    }
}