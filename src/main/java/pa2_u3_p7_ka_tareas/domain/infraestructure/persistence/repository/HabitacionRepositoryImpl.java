package pa2_u3_p7_ka_tareas.domain.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ka_tareas.domain.model.Habitacion;
import pa2_u3_p7_ka_tareas.domain.reposistory.HabitacionRepository;

@ApplicationScoped
public class HabitacionRepositoryImpl implements HabitacionRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void insertar(Habitacion habitacion) {
        this.entityManager.persist(habitacion);
    }

    @Override
    public void actualizar(Habitacion habitacion) {
        this.entityManager.merge(habitacion);
    }

    @Override
    public Habitacion buscarporId(Integer id) {
        return this.entityManager.find(Habitacion.class, id);
    }

    @Override
    public void elimar(Integer id) {
        Habitacion habitacion = this.entityManager.find(Habitacion.class, id);
        if (habitacion != null) {
            this.entityManager.remove(habitacion);
        }
    }

}
