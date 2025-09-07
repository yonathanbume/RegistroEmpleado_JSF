package gm.zona_fit.controlador;
import java.util.List;
import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.servicio.IClienteServicio;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
//import org.springframework.stereotype.Controller;
@Component
//para que lombok genere los metodos get y set
@Data
//la infomracion se mantiene mientras el usuario este en la vista
@ViewScoped
@Named("indexControlador")
public class IndexControlador {
    //inyectamos el servicio
    @Autowired
    IClienteServicio clienteServicio;
    private List<Cliente> clientes;
    private Cliente clienteSeleccionado;
    private static final Logger logger=
    LoggerFactory.getLogger(IndexControlador.class);
    @PostConstruct
    public void init(){
        this.cargarDatos();
    }
    public void cargarDatos(){
        logger.info("Cargando los clientes");
        this.clientes=clienteServicio.listarClientes();
        //imprimimos el listado del cliente 
        this.clientes.forEach(cliente -> {  logger.info("Cliente: "+cliente.toString());  });
        
    }
    public void agregarCliente(){
        this.clienteSeleccionado=new Cliente();
    }
}
