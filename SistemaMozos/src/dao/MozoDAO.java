package dao;

import Model.Mozo;
import java.util.List;

public interface MozoDAO {
    boolean insertar(Mozo mozo);
    List<Mozo> listarTodos();
    Mozo buscarPorId(int idMozo);
    Mozo buscarPorUsuario(String usuario); // <-- AGREGA ESTA LÍNEA
    boolean actualizar(Mozo mozo);
    boolean eliminar(int idMozo);
}