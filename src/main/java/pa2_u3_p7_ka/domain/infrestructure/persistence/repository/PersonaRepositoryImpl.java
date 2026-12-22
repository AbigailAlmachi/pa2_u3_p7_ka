package pa2_u3_p7_ka.domain.infrestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ka.domain.model.Persona;
import pa2_u3_p7_ka.domain.repository.PersonaRepository;

@ApplicationScoped
public class PersonaRepositoryImpl implements PersonaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Persona buscarPoId(Integer id) {
        return this.entityManager.find(Persona.class, id);
    }

    @Override
    public void insertar(Persona persona) {
        this.entityManager.persist(persona);
    }

    @Override
    public void actualizar(Persona persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void eliminar(Integer id) {
        Persona persona = this.entityManager.find(Persona.class, id);
        if (persona != null) {
            this.entityManager.remove(persona);
        }
    }
}