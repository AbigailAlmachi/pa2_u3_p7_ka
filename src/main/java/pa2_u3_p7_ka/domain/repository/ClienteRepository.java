package pa2_u3_p7_ka.domain.repository;

import pa2_u3_p7_ka.domain.model.Cliente;

public interface ClienteRepository {

    public Cliente buscarPoId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Cliente cliente);

    public void insertar(Cliente cliente);

}
