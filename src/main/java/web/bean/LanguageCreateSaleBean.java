package web.bean;

import java.io.Serializable;
import java.util.ResourceBundle;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("LanguageCreateSale")
@SessionScoped
public class LanguageCreateSaleBean implements Serializable {
	
	public String getTituloText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.Title");
	}

	public String getDescripcionText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.Description");
	}

	public String getPrecioText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.Price");
	}

	public String getFechaText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.PublicationDate");
	}

	public String getStatusText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.Status");
	}
	
	public String getCreateSaleText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.CreateProduct");
	}
	
	public String getCancelText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Close");
	}

	public String getUploadPictureText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.LoadPicture");
	}

	public String getTitle() {
		return ResourceBundle.getBundle("Etiquetas").getString("MainGUI.CreateSale");
	}

	public String getProductCreatedText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.ProductCreated");
	}
}
