package ec.edu.espoch.carreraciclista;

import java.util.List;

public interface CiclistaDAO {

    void guardar(Ciclista ciclista);
    Ciclista buscarPorId(int id);
    List<Ciclista> listar();
}