package pa2_u3_p7_ka_tareas.domain.reposistory;

import pa2_u3_p7_ka_tareas.domain.model.Hotel;

public interface HotelRepository {

    public void insertar(Hotel hotel);

    public void actualizar(Hotel hotel);

    public Hotel buscarporId(Integer id);

    public void elimar(Integer id);
    
}
