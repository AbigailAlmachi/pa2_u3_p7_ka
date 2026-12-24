package pa2_u3_p7_ka.domain.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ka.domain.model.Pedido;
import pa2_u3_p7_ka.domain.repository.PedidoRepository;

@ApplicationScoped
public class PedidoRepositoyImpl implements PedidoRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public Pedido buscarPoId(Integer id) {
                return this.entityManager.find(Pedido.class, id);

    }

    @Override
    public void eliminar(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        if (pedido != null) {
            this.entityManager.remove(pedido);
        }
    }

    @Override
    public void actualizar(Pedido pedido) {
                this.entityManager.merge(pedido);

    }

    @Override
    public void insertar(Pedido Pedido) {
        this.entityManager.persist(Pedido);
    }

}
