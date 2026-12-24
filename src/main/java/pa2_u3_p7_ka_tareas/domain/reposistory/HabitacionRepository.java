
package pa2_u3_p7_ka_tareas.domain.reposistory;

import pa2_u3_p7_ka_tareas.domain.model.Habitacion;

public interface HabitacionRepository {

    public void insertar(Habitacion habitacion);

    public void actualizar(Habitacion habitacion);

    public Habitacion buscarporId(Integer id);

    public void elimar(Integer id);
}
