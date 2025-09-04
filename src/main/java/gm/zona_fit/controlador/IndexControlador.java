package gm.zona_fit.controlador;
import java.util.List;
import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.servicio.IClienteServicio;
import jakarta.faces.view.ViewScoped;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Controller;
@component
//para que lombok genere los metodos get y set
@Data
//la infomracion se mantiene mientras el usuario este en la vista
@ViewScoped
public class IndexControlador {
    //inyectamos el servicio
    @ViewScoped
    IClienteServicio clienteServicio;
    private List<Cliente> clientes;
    private static final Logger logger=
    LoggerFactory.getLogger(IndexControlador.class);
}
