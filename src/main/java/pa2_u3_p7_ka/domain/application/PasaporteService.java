package pa2_u3_p7_ka.domain.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ka.domain.model.Pasaporte;
import pa2_u3_p7_ka.domain.repository.PasaporteRepository;

@ApplicationScoped
@Transactional
public class PasaporteService {

    @Inject
    private PasaporteRepository pasaporteRepository;

    public Pasaporte buscarPorId(Integer id) {
        return this.pasaporteRepository.buscarPoId(id);
    }

    public void insertar(Pasaporte pasaporte) {
        this.pasaporteRepository.insertar(pasaporte);
    }

    public void actualizar(Pasaporte pasaporte) {
        this.pasaporteRepository.actualizar(pasaporte);
    }

    public void eliminar(Integer id) {
        this.pasaporteRepository.eliminar(id);
    }

}