package Controller;

import Model.Mozo;
import dao.MozoDAO;
import dao.impl.MozoDAOImpl;

import java.util.List;

public class MozoController {

    private MozoDAO mozoDAO = new MozoDAOImpl();

    public boolean registrar(Mozo mozo) {
        if (mozo.getDni() == null || mozo.getDni().length() != 8) {
            System.out.println("Error: El DNI debe tener 8 dígitos.");
            return false;
        }
        if (mozo.getUsuario() == null || mozo.getUsuario().trim().isEmpty()) {
            System.out.println("Error: El usuario no puede estar vacío.");
            return false;
        }
        return mozoDAO.insertar(mozo);
    }

    public List<Mozo> listarTodos() {
        return mozoDAO.listarTodos();
    }

    public Mozo buscarPorId(int id) {
        return mozoDAO.buscarPorId(id);
    }

    public boolean actualizar(Mozo mozo) {
        if (mozo.getIdMozo() <= 0) {
            System.out.println("Error: ID de mozo inválido.");
            return false;
        }
        return mozoDAO.actualizar(mozo);
    }

    public boolean eliminar(int id) {
        return mozoDAO.eliminar(id);
    }
}