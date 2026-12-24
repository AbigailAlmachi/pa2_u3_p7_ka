package pa2_u3_p7_ka.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pa2_u3_p7_ka.domain.application.ClienteService;
import pa2_u3_p7_ka.domain.application.PasaporteService;
import pa2_u3_p7_ka.domain.application.PedidoService;
import pa2_u3_p7_ka.domain.application.PersonaService;
import pa2_u3_p7_ka.domain.model.Cliente;
import pa2_u3_p7_ka.domain.model.Pedido;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private ClienteService clienteService;

    @Inject
    private PedidoService pedidoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

        Cliente c1 = new Cliente();
        c1.setNombre("Abigail");
        c1.setCedula("1751037738");

        Pedido p1 = new Pedido();
        p1.setFecha(LocalDate.now());
        p1.setNumero("PED-001");
        p1.setCliente(c1);

        Pedido p2 = new Pedido();
        p2.setFecha(LocalDate.now());
        p2.setNumero("PED-002");
        p2.setCliente(c1);


        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(p1);
        pedidos.add(p2);
        c1.setPedidos(pedidos);

        this.clienteService.insertar(c1);

        System.out.println(c1);
        System.out.println(p1);
    
        System.out.println(p2);
        return 0;
    }

}