package web.bean;
import java.io.Serializable;
import java.util.Locale;
import java.util.ResourceBundle;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named; 


@Named("Start")
@SessionScoped
public class StartBean implements Serializable{
	


	public String getopcion() {
		return ResourceBundle.getBundle("Etiquetas").getString("MainGUI.SelectOption");
	}


	public String getCreateSaleText() {
		return ResourceBundle.getBundle("Etiquetas").getString("MainGUI.CreateSale");
	}


	public String getQuerySaleText() {
		return ResourceBundle.getBundle("Etiquetas").getString("MainGUI.QuerySales");
	}

	public String querySale() {return "okQuery";}
	public String createSale() {return "okCreate";}
	
	public String idiomaEspanol() {
		Locale.setDefault(new Locale("es"));
		return "idAct";
	}
	
	
	public String idiomaIngles() {
		Locale.setDefault(new Locale("en"));
		return "idAct";
	}
	
	
	public String idiomaEuskera() {
		Locale.setDefault(new Locale("eus"));
		return "idAct";
	}
}
