package pa2_u3_p7_ka.domain.repository;

import pa2_u3_p7_ka.domain.model.Pedido;

public interface PedidoRepository {

    public Pedido buscarPoId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Pedido pedido);

    public void insertar(Pedido Pedido);

}
