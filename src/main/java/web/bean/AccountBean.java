package web.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import businessLogic.BLFacade;
import domain.Buyer;
import domain.Seller;
import domain.User;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("AccountBean")
@SessionScoped
/**
 * Bean del manejo de cuentas, tanto usarla, crear o iniciar sesion
 */
public class AccountBean implements Serializable{

	//Por ser serializable
	private static final long serialVersionUID = 1L;
	//Atributos
	private String email;
	private String pass;
	private User sellerLoged;
	private String name;
	private float saldoSumar;

	private List<String> listaTipos=new ArrayList<>();
	private String userType;

	public AccountBean() {
		listaTipos.add("Buyer");
		listaTipos.add("Seller");
		setUserType(listaTipos.get(0));
	}
	
	//Getters y setters de los atributos
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public User getSellerLoged() {
		return sellerLoged;
	}
	public void setSellerLoged(User sellerLoged) {
		this.sellerLoged = sellerLoged;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUserType() {
		return userType;
	}
	public void setUserType(String userType) {
		this.userType=userType;
	}
	
	public List<String> getListaTipos(){
		return listaTipos;
	}
	
	public void setListaTipos(List<String> listaTipos) {
		this.listaTipos = listaTipos;
	}
		
	//Para no repetir codigo por cada vez
	private void limpiarCampos() {
		setEmail(null);
		setPass(null);
		setName(null);
		setUserType(listaTipos.get(0));
	}
	
	//Hace login, mira si esta bien el email y la contraseña y si es asi lo guarda y cambia de pantalla
	public String login() {
		//Mira si la cuenta existe, si es asi lo guarda 
		BLFacade facade = BLFacadeBean.getBusinessLogic();
		//Lo busca en la bd
		User logedSeller=facade.isLogged(email, pass);
		
		//Si lo encuentra lo guarda en la variable y limpia el resto
		if(logedSeller!=null) {
			setSellerLoged(logedSeller);
			limpiarCampos();

			return "loginOk";
		}else {
			//Si no limpia el resto y muestra un error
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("Acces.ErrorLogin")));
			limpiarCampos();
			return "logedFail";
		}
	}
	
	//Para volver hacia atras borra los campos para que no se guarden
	public String cancel() {
		limpiarCampos();
		setSellerLoged(null);
		return "cancel";
	}
	
	public float getSaldoSumar() {
		return saldoSumar;
	}

	public void setSaldoSumar(float saldoSumar) {
		this.saldoSumar = saldoSumar;
	}

	public float getSaldo() {
		if (sellerLoged instanceof Buyer) {
			return ((Buyer) sellerLoged).getSaldo();
		}
		return 0;
	}
	
	//Para registrarse
	public String register() {
		//Crea una cuenta nueva en caso de que no exista, nos lo dice el metodo createaccount, si se crea se guarda
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		
		//Comprobacion de errores en email
		if(email==null||email.equals("")||!email.contains("@")) {
			FacesContext.getCurrentInstance().addMessage("form:email", new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("Acces.ErroremailRegister")));
			return"";
		}
		
		//Si se crea bien devuelve 1 (o 2 si es buyer en duda si hacer) guarda los datos en la varaible y limpia el resto
		int r=0;
		User s=null;
		if(userType==null){
			//Algo hay mal sobre el tipo de cuenta, no se ha seleccionado
			FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("Access.ErrorAccountTipe")));
			return "";
		}else if(userType.equals("Buyer")) {
			r=facade.createAccount(email, name, pass, false);
			s=new Buyer(email,name,pass);
		}else if(userType.equals("Seller")) {
			r=facade.createAccount(email, name, pass, true);
			s=new Seller(email,name,pass);
		}else {
			//Algo hay mal sobre el tipo de cuenta, no se ha seleccionado
			FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("Access.ErrorAccountTipe")));
			return "";
		}
		if(r!=0) {
			setSellerLoged(s);
			limpiarCampos();
			return "OkNewAccount";			
		}else {
			//Si no lo crea da un error
			FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("Acces.ErrorNewAccount")));
			return "";
		}
	}
	
	//Para eliminar la cuenta
	public String deleteAccount() {
		if(sellerLoged!=null) {
			BLFacade facade=BLFacadeBean.getBusinessLogic();
			boolean result=facade.deleteAccount(sellerLoged.getEmail());
			if(result) return "cancel";
			return "";
		}else {
			return "";
		}
	}
	
	
	//se suma el saldo indicado en la variable saldoSumer
	public void sumSaldo() {
		if(sellerLoged instanceof Buyer) {
			BLFacade facade=BLFacadeBean.getBusinessLogic();
			facade.updateSaldoBuyer((Buyer) sellerLoged, saldoSumar);
			saldoSumar=0;
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("Acces.buyerSumSaldo")));
		}else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(ResourceBundle.getBundle("Etiquetas").getString("Acces.ErrSumSaldo")));
		}
	}
	
	//Devuelve si es una cuenta buyer
	public boolean isBuyerAccount() {
		return sellerLoged instanceof Buyer;
	}
	
}
