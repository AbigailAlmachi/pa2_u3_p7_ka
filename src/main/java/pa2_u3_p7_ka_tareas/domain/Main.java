package pa2_u3_p7_ka_tareas.domain;

import java.util.ArrayList;
import java.util.List;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pa2_u3_p7_ka_tareas.domain.application.HabitacionService;
import pa2_u3_p7_ka_tareas.domain.application.HotelService;
import pa2_u3_p7_ka_tareas.domain.application.MascotaService;
import pa2_u3_p7_ka_tareas.domain.application.MicrochipService;
import pa2_u3_p7_ka_tareas.domain.model.Habitacion;
import pa2_u3_p7_ka_tareas.domain.model.Hotel;
import pa2_u3_p7_ka_tareas.domain.model.Microchip;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private HotelService hotelService;

    @Inject
    private HabitacionService habitacionService;

    public static void main(String... arg) {
        Quarkus.run(Main.class, arg);
    }

    @Override
    public int run(String... args) throws Exception {

        Hotel h1 = new Hotel();
        h1.setNombre("Hotel Miraflores");
        h1.setDireccion("Av. Sozoranga");

        Habitacion ha1 = new Habitacion();
        ha1.setNumero("103");
        ha1.setPrecio(50.0);
        ha1.setHotel(h1);

        Habitacion ha2 = new Habitacion();
        ha2.setNumero("104");
        ha2.setPrecio(100.0);
        ha2.setHotel(h1);

        List<Habitacion> habitaciones = new ArrayList<>();
        habitaciones.add(ha1);
        habitaciones.add(ha2);
        h1.setHabitaciones(habitaciones);

        this.hotelService.insertar(h1);

        System.out.println(h1);
        System.out.println(ha1);

        System.out.println(ha2);

        return 0;
    }

}
