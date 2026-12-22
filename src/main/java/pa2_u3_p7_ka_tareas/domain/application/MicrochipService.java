package pa2_u3_p7_ka_tareas.domain.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ka_tareas.domain.model.Microchip;
import pa2_u3_p7_ka_tareas.domain.reposistory.MicrochipRepository;

@ApplicationScoped
@Transactional
public class MicrochipService {

    @Inject
    private MicrochipRepository microchipRepository;

    public void insertar(Microchip microchip){
        this.microchipRepository.insertar(microchip);
    }

    public void actualizar(Microchip microchip){
        this.microchipRepository.actualizar(microchip);
    }

    public Microchip buscarPorId(Integer id){
        return this.microchipRepository.buscarporId(id);
    }

    public void eliminar(Integer id){
        this.microchipRepository.elimar(id);
    }


}
