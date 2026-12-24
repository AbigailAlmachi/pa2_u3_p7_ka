package pa2_u3_p7_ka.domain.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ka.domain.model.Cliente;
import pa2_u3_p7_ka.domain.repository.ClienteRepository;

@ApplicationScoped
@Transactional
public class ClienteService {
    
    @Inject
    private ClienteRepository clienteRepository;

    public Cliente buscarPorId(Integer id) {
        return this.clienteRepository.buscarPoId(id);
    }

    public void insertar(Cliente cliente) {
        this.clienteRepository.insertar(cliente);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.actualizar(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteRepository.eliminar(id);
    }

}
