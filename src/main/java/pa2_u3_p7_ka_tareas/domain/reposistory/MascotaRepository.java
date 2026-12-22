package pa2_u3_p7_ka_tareas.domain.reposistory;

import pa2_u3_p7_ka_tareas.domain.model.Mascota;

public interface MascotaRepository {

    public void insertar(Mascota mascota);

    public void actualizar(Mascota mascota);

    public Mascota buscarporId(Integer id);

    public void elimar(Integer id);
    
}
