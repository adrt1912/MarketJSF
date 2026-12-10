package web.bean;

import java.io.Serializable;
import java.util.Locale;
import java.util.ResourceBundle;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("LanguageBean")
@SessionScoped
/**
 * Este bean solo maneja textos con sus idiomas
 */
public class LanguageBean implements Serializable {
	
	
	//Por el serializable
	private static final long serialVersionUID = 1L;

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
	
	//Este bean es solo para textos y traducciones, asi los separo de la logica de calculo
	//Muchos de estos son creados por nosotros en los archivos de idiomas
	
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
	
	public String getCreateProductText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.CreateProduct");
	}
	
	public String getCancelText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Close");
	}

	public String getUploadPictureText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.LoadPicture");
	}

	public String getProductCreatedText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.ProductCreated");
	}
	
	public String getbuttonBuscarText() {
		return ResourceBundle.getBundle("Etiquetas").getString("QuerySalesGUI.Search");
	}
	
	public String getinfoQuery() {
		return ResourceBundle.getBundle("Etiquetas").getString("QuerySalesGUI.Products");
	}
	
	public String gettituloTotalText() {
		return ResourceBundle.getBundle("Etiquetas").getString("QuerySalesGUI.FindProducts");
	}
	
	public String getSaleIngoText() {
		return ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGUI.Title");
	}
	
	public String geterrorCampoVacio() {
		return ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ParamNullException");
	}
	
	public String getVerMas() {
		return ResourceBundle.getBundle("Etiquetas").getString("QuerySalesGUI.SeeMore");
	}
	
	public String getImageText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.Image");
	}
	
	public String getLogInText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.logIn");
	}
	
	public String getRegisterText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.register");
	}
	
	public String getopcion() {
		return ResourceBundle.getBundle("Etiquetas").getString("MainGUI.SelectOption");
	}

	public String getCreateSaleText() {
		return ResourceBundle.getBundle("Etiquetas").getString("MainGUI.CreateSale");
	}

	public String getQuerySaleText() {
		return ResourceBundle.getBundle("Etiquetas").getString("MainGUI.QuerySales");
	}
	
	public String getLogOutText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.logout");
	}
	
	public String getNameText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.name");
	}
	
	public String getPassText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.password");
	}
	public String getMySalesText() {
		return ResourceBundle.getBundle("Etiquetas").getString("QuerySaleGUI.MySales");
	}
	
	public String getOtherSalesText() {
		return ResourceBundle.getBundle("Etiquetas").getString("QuerySaleGui.OtherSales");
	}
	
	public String getDeleteText() {
		return ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGUI.Delete");
	}
	
	public String getcomprarText() {
		return ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGUI.buy");
	}
	
	public String getSumSaldoText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.plusSaldo");
	}
	
	public String getmyBuysText() {
		return ResourceBundle.getBundle("Etiquetas").getString("QuerySaleGui.MyBuysText");
	}
	
	public String getTipoCuentaText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.tipoCuenta");
	}
	
	public String getErrorDataSumSaldo() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.ErrDataSumSaldo");
	}
	
	public String getErrSaldoGreaterThan0() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.ErrSaldoGreaterThan0");
	}
	
	public String getErrorBuyerAccountText() {
		return ResourceBundle.getBundle("Etiquetas").getString("CreateSaleGUI.ErrorBuyerAccount");
	}

	public String getSaludoText (){
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.saludo");
	}
	
	public String getDeleteAccountText() {
		return ResourceBundle.getBundle("Etiquetas").getString("Acces.deleteAccount");
		}
	
	
}
