package web.bean;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import businessLogic.BLFacade;
import domain.Sale;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("querySale")
@SessionScoped
public class QuerySaleBean implements Serializable{

	private String paramBusqueda;
	private Sale saleSeleccionado;
	private List<Sale> productos=new ArrayList<Sale>();
	
	public QuerySaleBean() {
		BLFacade facade = BLFacadeBean.getBusinessLogic();
		setProductos(facade.getSales(""));
	}

	public String getParamBusqueda() {
		return paramBusqueda;
	}

	public void setParamBusqueda(String paramBusqueda) {
		this.paramBusqueda = paramBusqueda;
	}

	public List<Sale> getProductos() {
		return productos;
	}

	public void setProductos(List<Sale> usuarios) {
		this.productos = usuarios;
	}
	
	public void mostrarFiltrado() {
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		List<Sale> listaTotal=facade.getSales(paramBusqueda);
		productos.clear();
		productos.addAll(listaTotal);
	}
	
	public void filtrarMisVentas(String email) {
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		List<Sale> listaTotal=facade.getPublishedSalesByEmail(email, true);
		productos.clear();
		productos.addAll(listaTotal);
	}
	
	public void filtrarOtrasVentas(String email) {
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		List<Sale> listaTotal=facade.getPublishedSalesByEmail(email, false);
		productos.clear();
		productos.addAll(listaTotal);
	}
	
	public String itemSelect() {
		return "changeViewP";
	}

	public Sale getSaleSeleccionado() {
		return saleSeleccionado;
	}

	public void setSaleSeleccionado(Sale saleSeleccionado) {
		this.saleSeleccionado = saleSeleccionado;
	}
	
	public String getParseDate() {
		return new SimpleDateFormat("dd-MM-yyyy").format(saleSeleccionado.getPublicationDate());
	}
	
	public String deleteSale(String emailUserUsando) {
		BLFacade facade=BLFacadeBean.getBusinessLogic();

		try{
			boolean result = facade.deleteSale(saleSeleccionado.getSaleNumber(),emailUserUsando);
			
			if(result) {
				setProductos(facade.getSales(""));
				saleSeleccionado = null;

				return "cancel";
			}
			else {
				FacesContext.getCurrentInstance().addMessage("form:errorDelete", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGui.ErrorNoDelete")));				
				return "";
			}
		}catch(Exception e) {
			FacesContext.getCurrentInstance().addMessage("form:errorDelete", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGui.ErrorNoDelete")));
			e.printStackTrace();
			return "";
		}
	}
	
	
	//Para obtener el nombre del estado, ya que de normal se guarrda como un numero
	public String getStatus() {
		return getStatusStr(saleSeleccionado.getStatus());
	}
	
	public static ArrayList<String> getStatusArr() {
		String lang=Locale.getDefault().toString();
		if (lang.compareTo("en")==0) 
			return new ArrayList<String>(Arrays.asList("New","Very Good","Acceptable","Very Used"));
		if (lang.compareTo("es")==0) 
			return new ArrayList<String>(Arrays.asList("Nuevo","Muy Bueno","Aceptable","Lo ha dado todo"));
		if (lang.compareTo("eus")==0) 
			return new ArrayList<String>(Arrays.asList("Berria","Oso Ona","Egokia","Oso zaharra"));
		return new ArrayList<String>(Arrays.asList("Nuevo","Muy Bueno","Aceptable","Lo ha dado todo"));
	}
	public static String getStatusStr(int t) {
		ArrayList<String> status=getStatusArr();
		return status.get(t);
	}
}
