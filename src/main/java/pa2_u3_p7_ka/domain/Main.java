package pa2_u3_p7_ka.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pa2_u3_p7_ka.domain.application.PasaporteService;
import pa2_u3_p7_ka.domain.application.PersonaService;
import pa2_u3_p7_ka.domain.model.Pasaporte;
import pa2_u3_p7_ka.domain.model.Persona;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        /*
        // insertar persona sin pasaporte
        Persona p1 = new Persona();
        p1.setCedula("1751037738");
        p1.setNombre("Abigail");
        this.personaService.insertar(p1);
         */

        // insertar persona con pasaporte
        /*
        Persona p2 = new Persona();
        p2.setCedula("1751037746");
        p2.setNombre("Alexander");
        //this.personaService.insertar(p2);
        //comento lo de arriba pero tengo que generar un desencadenamiento en cascada
         
        Pasaporte pa = new Pasaporte();
        pa.setFechaEmision(LocalDate.now());
        pa.setNumero("jjjdnfnv344");
        
        pa.setPersona(p2);
        this.pasaporteService.insertar(pa);
          
         */
        /* 
        Persona per = this.personaService.buscarPorId(1);
        System.out.println("Persona encontrada: " + per);
    
        */

         
        Pasaporte pass = this.pasaporteService.buscarPorId(2);
        System.out.println(pass.getNumero());
        System.out.println(pass.getFechaEmision());
        

        return 0;
    }

}