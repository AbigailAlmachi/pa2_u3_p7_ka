package pa2_u3_p7_ka_tareas.domain.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ka_tareas.domain.model.Mascota;
import pa2_u3_p7_ka_tareas.domain.reposistory.MascotaRepository;

@ApplicationScoped
@Transactional
public class MascotaService {

    @Inject
    private MascotaRepository mascotaRepository;

    public void insertar(Mascota mascota){
        this.mascotaRepository.insertar(mascota);
    }

    public void actualizar(Mascota mascota){
        this.mascotaRepository.actualizar(mascota);
    }

    public Mascota buscarPorId(Integer id){
        return this.mascotaRepository.buscarporId(id);
    }

    public void eliminar(Integer id){
        this.mascotaRepository.elimar(id);
    }

}
