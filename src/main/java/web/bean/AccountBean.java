package web.bean;

import java.io.Serializable;

import businessLogic.BLFacade;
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
	
	//Para no repetir codigo por cada vez
	private void limpiarCampos() {
		setEmail(null);
		setPass(null);
		setName(null);
	}
	
	//Hace login, mira si esta bien el email y la contraseña y si es asi lo guarda y cambia de pantalla
	public String login() {
		//Mira si la cuenta existe, si es asi lo guarda 
		BLFacade facade = BLFacadeBean.getBusinessLogic();
		//Lo busca en la bd
		Seller logedSeller=facade.isLogged(email, pass);
		
		//Si lo encuentra lo guarda en la variable y limpia el resto
		if(logedSeller!=null) {
			setSellerLoged(logedSeller);
			limpiarCampos();

			return "loginOk";
		}else {
			//Si no limpia el resto y muestra un error
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("No se ha podido acceder a la cuenta"));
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
	
	//Para registrarse
	public String register() {
		//Crea una cuenta nueva en caso de que no exista, nos lo dice el metodo createaccount, si se crea se guarda
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		
		//Comprobacion de errores en email
		if(email.equals("")||email==null||!email.contains("@")) {
			FacesContext.getCurrentInstance().addMessage("form:email", new FacesMessage("El email ha de tener un @"));
			return"";
		}
		
		int r=facade.createAccount(email, name, pass, true);
		//Si se crea bien devuelve 1 (o 2 si es buyer en duda si hacer) guarda los datos en la varaible y limpia el resto
		if(r!=0) {
			User s=new User(email);
			s.setEmail(email);
			s.setPassword(pass);
			s.setName(name);
			setSellerLoged(s);
			limpiarCampos();

			return "OkNewAccount";
		}else {
			//Si no lo crea da un error
			FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("No se ha podido"));
			return "";
		}
	}
}
