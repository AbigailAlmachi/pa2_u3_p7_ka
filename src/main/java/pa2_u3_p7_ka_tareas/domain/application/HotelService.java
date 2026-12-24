package pa2_u3_p7_ka_tareas.domain.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ka_tareas.domain.model.Hotel;
import pa2_u3_p7_ka_tareas.domain.reposistory.HotelRepository;

@ApplicationScoped
@Transactional
public class HotelService {

    @Inject
    private HotelRepository hotelRepository;

    public void insertar(Hotel hotel){
        this.hotelRepository.insertar(hotel);
    }

    public void actualizar(Hotel hotel){
        this.hotelRepository.actualizar(hotel);
    }

    public Hotel buscarPorId(Integer id){
        return this.hotelRepository.buscarporId(id);
    }

    public void eliminar(Integer id){
        this.hotelRepository.elimar(id);
    }
}
