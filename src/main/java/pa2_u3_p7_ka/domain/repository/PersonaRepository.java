package pa2_u3_p7_ka.domain.repository;

import pa2_u3_p7_ka.domain.model.Persona;

public interface PersonaRepository {

    public Persona buscarPoId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Persona persona);

    public void insertar(Persona persona);

}
