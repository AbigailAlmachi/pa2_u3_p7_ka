package pa2_u3_p7_ka.domain.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ka.domain.model.Pedido;
import pa2_u3_p7_ka.domain.repository.PedidoRepository;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public Pedido buscarPorId(Integer id) {
        return this.pedidoRepository.buscarPoId(id);
    }

    public void insertar(Pedido pedido) {
        this.pedidoRepository.insertar(pedido);
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.actualizar(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.eliminar(id);
    }
}