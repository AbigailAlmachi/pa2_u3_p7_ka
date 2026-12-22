package pa2_u3_p7_ka_tareas.domain.reposistory;

import pa2_u3_p7_ka_tareas.domain.model.Microchip;

public interface MicrochipRepository {

    public void insertar(Microchip microchip);

    public void actualizar(Microchip microchip);

    public Microchip buscarporId(Integer id);

    public void elimar(Integer id);

}
