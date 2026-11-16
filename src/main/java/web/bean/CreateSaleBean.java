package web.bean;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import org.primefaces.event.SelectEvent;

import businessLogic.BLFacade;
import gui.Utils;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Named; 


@Named("CreateSale")
@SessionScoped
public class CreateSaleBean implements Serializable{

	private String titulo;
	private Date fecha;
	private float precio;
	private String descripcion;
	private String status;
	private List<String> tipoStatus=new ArrayList<String>();
	private File targetFile=null;
	private BufferedImage targetImg;

	
	public CreateSaleBean() {
		this.tipoStatus = Utils.getStatus();
		this.status=tipoStatus.get(0);
	}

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
	public void onDateSelect(SelectEvent event) {
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Fecha escogida: "+event.getObject()));
	}
	
	public void statusListener(AjaxBehaviorEvent event) {
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("El tipo del usuario:"+tipoStatus));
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

	public String goBack() {return "cancel";}

	public void bajarImagen() {
	
	}
	
	public void createSale() {
		
			try {
				BLFacade facade = BLFacadeBean.getBusinessLogic();
				facade.createSale(titulo, descripcion, tipoStatus.indexOf(status), precio, fecha, "seller1@gmail.com", targetFile);
				FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.ProductCreated")));
			} catch (Exception e1) {
				e1.printStackTrace();
				FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.ProductCreated")));
			}
	}
}
