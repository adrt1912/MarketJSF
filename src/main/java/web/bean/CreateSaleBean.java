package web.bean;
import java.io.Serializable;
import java.util.ResourceBundle;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named; 


@Named("CreateSale")
@SessionScoped
public class CreateSaleBean implements Serializable{

	private String tituloText=ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.Title");
	private String titulo;
	
	
	public String getTituloText() {
		return tituloText;
	}

	public void setTituloText(String tituloText) {
		this.tituloText = tituloText;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	

}
