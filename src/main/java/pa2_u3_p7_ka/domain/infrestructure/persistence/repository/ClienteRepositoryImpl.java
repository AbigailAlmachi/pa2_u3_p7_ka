package pa2_u3_p7_ka.domain.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ka.domain.model.Cliente;
import pa2_u3_p7_ka.domain.repository.ClienteRepository;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Cliente buscarPoId(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void eliminar(Integer id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        if (cliente != null) {
            this.entityManager.remove(cliente);
        }
    }

    @Override
    public void actualizar(Cliente cliente) {
        this.entityManager.merge(cliente);

    }

    @Override
    public void insertar(Cliente cliente) {
        this.entityManager.persist(cliente);

    }

}
