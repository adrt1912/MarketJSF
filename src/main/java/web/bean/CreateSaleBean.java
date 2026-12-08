package web.bean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import org.primefaces.event.SelectEvent;

import businessLogic.BLFacade;
import domain.Sale;
import exceptions.SaleAlreadyExistException;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Named;
import jakarta.servlet.http.Part;

@Named("CreateSale")
@RequestScoped
public class CreateSaleBean implements Serializable{

	//Por el serializable
	private static final long serialVersionUID = 1L;
	
	//Atributos
	private String titulo;
	private Date fecha;
	private float precio;
	private String descripcion;
	private String status;
	private List<String> tipoStatus=new ArrayList<String>();
	
	//Para la imagen, Part es lo que guarda el xhtml, y File el que debemos pasar al metodo create Sale
	private Part archivo;

	//Constructor para que tenga valores el desplegable
	public CreateSaleBean() {
		this.tipoStatus = getStatusString();
		this.status=tipoStatus.get(0);
	}

	//Getters y setters
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	public List<String> getTipoStatus() {
		 return tipoStatus;
	} 
	public void setTipoStatus(List<String> tipos) {
		this.tipoStatus=tipos;
	}
	//Para el calendario de la fecha
	public void onDateSelect(SelectEvent<Date> event) {
		this.fecha= event.getObject();
		checkFecha();
	}
	
	public void statusListener(AjaxBehaviorEvent event) {
		checkFecha();
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Part getArchivo() {
		return archivo;
	}

	public void setArchivo(Part archivo) {
		this.archivo = archivo;
	}
	
	//Crear un sale, recibe el email del seller por parametro
	public void createSale(String email) {
		//Comprueba qeu hay fecha
		if(checkFecha())
			try {
			
				if(email!=null) {
					//Se obtiene el buisness logic y se inserta, si todo bien se muestra un mensaje
					
					BLFacade facade = BLFacadeBean.getBusinessLogic();
					
					//Se pasan los datos
					Sale u=facade.createSale(titulo, descripcion, tipoStatus.indexOf(status), precio, fecha, email, archivo);
					if(u!=null) {
						//Todo correcto
						FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.ProductCreated")));
					}
					else {
						//Algo falló
						FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.ErrorBuyerAccount")));
					}

					//Se reinician los valores
					setArchivo(null);
					setTitulo(null);
					setPrecio(0);
					setDescripcion(null);
					setFecha(null);
				}else {
					//Si no hay foto pone un texto error junto al boton de subir
					FacesContext.getCurrentInstance().addMessage("form:campoArchivo", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ErrorAccount")));
				}
			} catch (SaleAlreadyExistException e1) {
				//No compruebo si ya existe, ya que sino salta una excepcion y entra aqui
				e1.printStackTrace();
				FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.SaleAlreadyExist")));
			}catch(Exception e) {
				//Si hay otro error
				e.printStackTrace();
				FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Error"));
			}
	}
	
	//Comprueba que hay fecha rellenada o si es correcta
	public boolean checkFecha() {
		if(fecha==null) {
			FacesContext.getCurrentInstance().addMessage("form:campoFecha", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.DateNull")));
			return false;
		}else if(!fecha.after(new Date())){
			FacesContext.getCurrentInstance().addMessage("form:campoFecha", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ErrorSaleMustBeLaterThanToday")));
			return false;
		}
		return true;
	}

	
	//De la clase del gui, solo para obtener lso estados del producto
	public static ArrayList<String> getStatusString() {
		String lang=Locale.getDefault().getLanguage();
		if (lang.compareTo("en")==0) 
			return new ArrayList<String>(Arrays.asList("New","Very Good","Acceptable","Very Used"));
		if (lang.compareTo("eus")==0) 
			return new ArrayList<String>(Arrays.asList("Berria","Oso Ona","Egokia","Oso zaharra"));
		return new ArrayList<String>(Arrays.asList("Nuevo","Muy Bueno","Aceptable","Lo ha dado todo"));
	}
	
	public static String getStatus(int t) {
		ArrayList<String> status=getStatusString();
		if(status!=null) return status.get(t);
		return "";
	}
	
}
