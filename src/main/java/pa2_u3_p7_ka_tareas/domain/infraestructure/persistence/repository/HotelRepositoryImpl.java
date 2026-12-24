package pa2_u3_p7_ka_tareas.domain.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ka_tareas.domain.model.Hotel;
import pa2_u3_p7_ka_tareas.domain.reposistory.HotelRepository;

@ApplicationScoped
public class HotelRepositoryImpl implements HotelRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void insertar(Hotel hotel) {
        this.entityManager.persist(hotel);
    }

    @Override
    public void actualizar(Hotel hotel) {
        this.entityManager.merge(hotel);
    }

    @Override
    public Hotel buscarporId(Integer id) {
        return this.entityManager.find(Hotel.class, id);
    }

    @Override
    public void elimar(Integer id) {
        Hotel hotel = this.entityManager.find(Hotel.class, id);
        if (hotel != null) {
            this.entityManager.remove(hotel);
        }
    }

}
