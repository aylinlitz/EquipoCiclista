
package ec.edu.espoch.carreraciclista;

import java.util.ArrayList;
import java.util.List;

public class CiclistaDAOImpl implements CiclistaDAO {

    private final List<Ciclista> lista = new ArrayList<>();

    @Override
    public void guardar(Ciclista ciclista) {
        lista.add(ciclista);
    }

    @Override
    public Ciclista buscarPorId(int id) {
        for (Ciclista c : lista) {
            if (c.getIdentificador() == id) {
                return c;
            }
        }
        return null;
    }

    @Override
    public List<Ciclista> listar() {
        return new ArrayList<>(lista);
    }
}