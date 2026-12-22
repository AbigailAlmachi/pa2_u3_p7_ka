package pa2_u3_p7_ka_tareas.domain.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ka_tareas.domain.model.Microchip;
import pa2_u3_p7_ka_tareas.domain.reposistory.MicrochipRepository;

@ApplicationScoped
public class MicrochipRepositoryImpl implements MicrochipRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void insertar(Microchip microchip) {
        this.entityManager.persist(microchip);
    }

    @Override
    public void actualizar(Microchip microchip) {
        this.entityManager.merge(microchip);
    }

    @Override
    public Microchip buscarporId(Integer id) {
        return this.entityManager.find(Microchip.class, id);
    }

    @Override
    public void elimar(Integer id) {
        Microchip microchip = this.entityManager.find(Microchip.class, id);
        if(microchip != null){
            this.entityManager.remove(microchip);
        }
    }

}
