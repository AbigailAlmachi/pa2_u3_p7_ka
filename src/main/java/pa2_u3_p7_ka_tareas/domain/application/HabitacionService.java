package pa2_u3_p7_ka_tareas.domain.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ka_tareas.domain.model.Habitacion;
import pa2_u3_p7_ka_tareas.domain.model.Mascota;
import pa2_u3_p7_ka_tareas.domain.reposistory.HabitacionRepository;

@ApplicationScoped
@Transactional
public class HabitacionService {

    @Inject
    private HabitacionRepository habitacionRepository;

    public void insertar(Habitacion habitacion){
        this.habitacionRepository.insertar(habitacion);
    }

    public void actualizar(Habitacion habitacion){
        this.habitacionRepository.actualizar(habitacion);
    }

    public Habitacion buscarPorId(Integer id){
        return this.habitacionRepository.buscarporId(id);
    }

    public void eliminar(Integer id){
        this.habitacionRepository.elimar(id);
    }
}
