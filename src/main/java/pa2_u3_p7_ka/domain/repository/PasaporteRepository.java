package pa2_u3_p7_ka.domain.repository;

import pa2_u3_p7_ka.domain.model.Pasaporte;

public interface PasaporteRepository {

    public Pasaporte buscarPoId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Pasaporte pasaporte);

    public void insertar(Pasaporte pasaporte);

}
