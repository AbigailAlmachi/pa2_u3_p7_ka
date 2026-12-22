package pa2_u3_p7_ka.domain.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ka.domain.model.Pasaporte;
import pa2_u3_p7_ka.domain.repository.PasaporteRepository;

@ApplicationScoped
public class PasaporteRepositoryImpl implements PasaporteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Pasaporte buscarPoId(Integer id) {
        return this.entityManager.find(Pasaporte.class, id);
    }

    @Override
    public void insertar(Pasaporte pasaporte) {
        this.entityManager.persist(pasaporte);
    }

    @Override
    public void actualizar(Pasaporte pasaporte) {
        this.entityManager.merge(pasaporte);
    }

    @Override
    public void eliminar(Integer id) {
        Pasaporte pasaporte = this.entityManager.find(Pasaporte.class, id);
        if (pasaporte != null) {
            this.entityManager.remove(pasaporte);
        }
    }
}