package DAOs;

import java.util.List;

public interface DAOGenerico<T> {
    void guardar(T entidad);

    T buscarPorId(Long id);

    void actualizar(T entidad);

    void eliminar(T entidad);

    List<T> buscarTodos();

}
