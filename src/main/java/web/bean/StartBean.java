package web.bean;
import java.io.Serializable;
import java.util.ResourceBundle;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named; 


@Named("Start")
@SessionScoped
public class StartBean implements Serializable{
	
	private String opcion=ResourceBundle.getBundle("Etiquetas").getString("MainGUI.SelectOption");
	private String createSaleText=ResourceBundle.getBundle("Etiquetas").getString("MainGUI.CreateSale");
	private String querySaleText=ResourceBundle.getBundle("Etiquetas").getString("MainGUI.QuerySales");

	public String getopcion() {
		return opcion;
	}

	public void setopcion(String introFrase) {
		this.opcion = introFrase;
	}

	public String getCreateSaleText() {
		return createSaleText;
	}

	public void setCreateSaleText(String createSaleText) {
		this.createSaleText = createSaleText;
	}

	public String getQuerySaleText() {
		return querySaleText;
	}

	public void setQuerySaleText(String querySaleText) {
		this.querySaleText = querySaleText;
	}
	
	public void querySale() {}
	public void createSale() {}
}
