package pa2_u3_p7_ka.domain.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ka.domain.model.Persona;
import pa2_u3_p7_ka.domain.repository.PersonaRepository;

@ApplicationScoped
@Transactional
public class PersonaService {

    @Inject
    private PersonaRepository personaRepository;

    public Persona buscarPorId(Integer id) {
        return this.personaRepository.buscarPoId(id);
    }

    public void insertar(Persona persona) {
        this.personaRepository.insertar(persona);
    }

    public void actualizar(Persona persona) {
        this.personaRepository.actualizar(persona);
    }

    public void eliminar(Integer id) {
        this.personaRepository.eliminar(id);
    }
}