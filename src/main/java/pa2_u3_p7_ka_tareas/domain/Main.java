package pa2_u3_p7_ka_tareas.domain;

import java.time.LocalDateTime;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pa2_u3_p7_ka_tareas.domain.application.MascotaService;
import pa2_u3_p7_ka_tareas.domain.application.MicrochipService;
import pa2_u3_p7_ka_tareas.domain.model.Mascota;
import pa2_u3_p7_ka_tareas.domain.model.Microchip;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private MascotaService mascotaService;

    @Inject
    private MicrochipService microchipService;

    public static void main(String... arg) {
        Quarkus.run(Main.class, arg);
    }

    @Override
    public int run(String... args) throws Exception {

        Microchip mis = this.microchipService.buscarPorId(1);
        System.out.println(mis.getCodigo());
        System.out.println(mis.getFechaImplante());

       
        return 0;
    }

}
