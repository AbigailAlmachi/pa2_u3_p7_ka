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

        /*
        Mascota m1 = new Mascota();
        m1.setNombre("Boddy");
        m1.setEspecie("Golden");
        this.mascotaService.insertar(m1);
         */

        /* 
        Mascota m2 = new Mascota();
        m2.setNombre("Rocky");
        m2.setEspecie("Labrador");

        Microchip mi = new Microchip();
        mi.setCodigo("16374");
        mi.setFechaImplante(LocalDateTime.now());

        mi.setMascota(mi);
        this.microchipService.insertar(mi);
        */

        Mascota mas = this.mascotaService.buscarPorId(1);
        System.out.println("Mascota encontrada: " + mas);
        Microchip mis = this.microchipService.buscarPorId(1);
        System.out.println("Microchip encontrado: " + mis);

        return 0;
    }

}
