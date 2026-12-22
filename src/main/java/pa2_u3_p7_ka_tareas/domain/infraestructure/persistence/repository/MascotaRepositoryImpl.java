package pa2_u3_p7_ka_tareas.domain.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ka_tareas.domain.model.Mascota;
import pa2_u3_p7_ka_tareas.domain.reposistory.MascotaRepository;

@ApplicationScoped
public class MascotaRepositoryImpl implements MascotaRepository{

    @Inject
    private EntityManager entityManager;

    @Override
    public void insertar(Mascota mascota) {
        this.entityManager.persist(mascota);
    }

    @Override
    public void actualizar(Mascota mascota) {
        this.entityManager.merge(mascota);

    }

    @Override
    public Mascota buscarporId(Integer id) {
        return this.entityManager.find(Mascota.class, id);
    }

    @Override
    public void elimar(Integer id) {
        Mascota mascota = this.entityManager.find(Mascota.class, id);
        if(mascota != null){
            this.entityManager.remove(mascota);
        }
    }

}
