package web.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import businessLogic.BLFacade;
import configuration.UtilDate;
import domain.Sale;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("querySale")
@RequestScoped
public class QuerySaleBean implements Serializable{

	private String paramBusqueda;
	private Sale saleSeleccionado;
	private List<Sale> productos=new ArrayList<Sale>();
	
	public QuerySaleBean() {
		Date today = UtilDate.trim(new Date());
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
		BLFacade facade = BLFacadeBean.getBusinessLogic();
		setProductos(facade.getSales(paramBusqueda));
	}
	
	public String cancel() {
		return "cancel";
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
}
