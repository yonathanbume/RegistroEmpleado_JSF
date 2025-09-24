package gm.zona_fit.controlador;
import java.util.List;
import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.servicio.IClienteServicio;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import lombok.Data;

import org.primefaces.PrimeFaces;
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
    public void guardarCliente(){
        logger.info("cliente a  Guardar"+this.clienteSeleccionado);
        //agregar
        if(this.clienteSeleccionado.getId()==null){
            this.clienteServicio.guardarCliente(this.clienteSeleccionado);
            this.clientes.add(this.clienteSeleccionado); 
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Agregado"));            
        }
        //modificar
        else{
            this.clienteServicio.guardarCliente(this.clienteSeleccionado);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Modificado"));
        }
        //ocultar la ventana modal
        PrimeFaces.current().executeScript("PF('VentanaModalCliente').hide()");
        //actualizar el datatable ajax
        PrimeFaces.current().ajax().update("forma-clientes:mensajes","forma-clientes:clientes-tabla");
        //reset del objeto cliente seleccionado
        this.clienteSeleccionado=null;
    }
    public void eliminarCliente(){
        logger.info("cliente a Eliminar"+this.clienteSeleccionado);
        this.clienteServicio.eliminarCliente(this.clienteSeleccionado);
        //eliminar el cliente de la lista
        this.clientes.remove(this.clienteSeleccionado);
        //reset del objeto cliente seleccionado
        this.clienteSeleccionado=null;
        FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Éxito", "Cliente eliminado");
        FacesContext.getCurrentInstance().addMessage(null, msg);
       // FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Eliminado"));
        PrimeFaces.current().ajax().update("forma-clientes:mensajes","forma-clientes:clientes-tabla");
    }
}
