package web.bean;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import businessLogic.BLFacade;
import domain.Buyer;
import domain.Sale;
import domain.Seller;
import domain.User;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("querySale")
@SessionScoped
public class QuerySaleBean implements Serializable{

	//Para el serialziable
	private static final long serialVersionUID = 1L;
	
	//Los atributos, el parametro de filtro
	private String paramBusqueda;
	//El sale que se entra a ver mas
	private Sale saleSeleccionado;
	//La lista de productos que se muestran
	private List<Sale> productos=new ArrayList<Sale>();
		
	//Al cargar se cogen todos los productos
	public QuerySaleBean() {
		BLFacade facade = BLFacadeBean.getBusinessLogic();
		setProductos(facade.getSales(""));
	}
	
	//Para que se vuelvan a poner todos los productos en venta al entrar, y no este afectado por la anterior sesion
	public String recharge() {
		BLFacade facade = BLFacadeBean.getBusinessLogic();
		setProductos(facade.getSales(""));
		return "okQuery";
	}

	//Getters y setters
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
	public Sale getSaleSeleccionado() {
		return saleSeleccionado;
	}

	public void setSaleSeleccionado(Sale saleSeleccionado) {
		this.saleSeleccionado = saleSeleccionado;
	}
	
	public String getParseDate() {
		//Por si acaso
		if(saleSeleccionado==null) return "";
		return new SimpleDateFormat("dd-MM-yyyy").format(saleSeleccionado.getPublicationDate());
	}
	
	public String getImage() {
		//Por si acaso
		if(saleSeleccionado==null) return "";
		return saleSeleccionado.getFile();
	}
	
	//Obtiene los objetos filtrados por el parametro de busqueda
	public void mostrarFiltrado() {
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		List<Sale> listaTotal=facade.getSales(paramBusqueda);
		productos.clear();
		productos.addAll(listaTotal);
	}
	
	//Obtiene las ventas del usuario registrado
	public void filtrarMisVentas(String email) {
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		List<Sale> listaTotal=facade.getPublishedSalesByEmail(email, true);
		productos.clear();
		productos.addAll(listaTotal);
	}
	
	//Obtiene las ventas que no son les usuario
	public void filtrarOtrasVentas(String email) {
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		List<Sale> listaTotal=facade.getPublishedSalesByEmail(email, false);
		productos.clear();
		productos.addAll(listaTotal);
	}
	
	//Muestra las que es dueño el buyer
	public void verMisCompras(String email) {
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		List<Sale> lista=facade.getBuyedSales(email);
		productos.clear();
		productos.addAll(lista);
	}	
		
	//Para borrar la venta
	public String deleteSale(String emailUserUsando) {
		BLFacade facade=BLFacadeBean.getBusinessLogic();

		try{
			//Por si acaso
			if(saleSeleccionado!=null) {
			//Le dice a la bd que la borre
			boolean result = facade.deleteSale(saleSeleccionado.getSaleNumber(),emailUserUsando);
			
			//Si lo hace correctamente sale 
			if(result) {
				setProductos(facade.getSales(""));
				saleSeleccionado = null;
				return "cancel";
				}
			}
			//Si no puede llegara aqui y dara el mensaje de error
			FacesContext.getCurrentInstance().addMessage("form:errorDelete", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGui.ErrorNoDeleteAccount")));				
			return "";
			
		}catch(Exception e) {
			FacesContext.getCurrentInstance().addMessage("form:errorDelete", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGui.ErrorNoDelete")));
			e.printStackTrace();
			return "";
		}
	}
	
	//Vende un producto, comprueba antes si es un buyer, y si es asi lo pasa a la fachada
	//En esencia la comprobacion de si es seller no hace falta ya porque solo se ve el boton si es buyer, pero por si acaso
	public void buySale(User buyer) {
		
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		if(buyer!=null) {
			if(buyer instanceof Seller) {
				FacesContext.getCurrentInstance().addMessage("form:errorCompra", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGUI.ErrorNoBuyerAccount")));
			}else {
				
				int id=saleSeleccionado.getSaleNumber();
				int result=facade.buySale(buyer.getEmail(), id);
				if(result==1) {
					FacesContext.getCurrentInstance().addMessage("form:errorCompra", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGUI.buySale")));
					//Para que se actualize el saldo del buyer que se esta mostrando
					Buyer b=(Buyer) buyer;
					b.setSaldo(b.getSaldo()-saleSeleccionado.getPrice());
					
					productos.remove(saleSeleccionado);
					
				}else if(result==0) {
					FacesContext.getCurrentInstance().addMessage("form:errorCompra", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("ShowSaleGUI.ErrorNoMoney")));
				}else {
					FacesContext.getCurrentInstance().addMessage("form:errorCompra", new FacesMessage("Error"));
				}			
			}	
		}else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Error"));
		}
	}
		
	//Para obtener el nombre del estado, ya que de normal se guarrda como un numero
	public String getStatus() {
		//Por si acaso
		if(saleSeleccionado==null) return "";
		return getStatusStr(saleSeleccionado.getStatus());
	}
	
	//Devuelve si es comprable, si lo vende un seller
	public boolean isBuyable() {
		return saleSeleccionado.getSeller() !=null && saleSeleccionado.getBuyer()==null;
	}
	
	
	
	public static ArrayList<String> getStatusArr() {
		String lang=Locale.getDefault().toString();
		if (lang.compareTo("en")==0) 
			return new ArrayList<String>(Arrays.asList("New","Very Good","Acceptable","Very Used"));
		if (lang.compareTo("eus")==0) 
			return new ArrayList<String>(Arrays.asList("Berria","Oso Ona","Egokia","Oso zaharra"));
		return new ArrayList<String>(Arrays.asList("Nuevo","Muy Bueno","Aceptable","Lo ha dado todo"));
	}
	public static String getStatusStr(int t) {
		ArrayList<String> status=getStatusArr();
		return status.get(t);
	}
}
