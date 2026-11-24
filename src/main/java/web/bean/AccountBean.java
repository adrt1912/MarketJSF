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
public class AccountBean implements Serializable{

	private String email;
	private String pass;
	private User sellerLoged;
	private String name;

	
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
	
	public String login() {
		//Mira si la cuenta existe, si es asi lo guarda 
		BLFacade facade = BLFacadeBean.getBusinessLogic();
		Seller logedSeller=facade.isLogged(email, pass);
		if(logedSeller!=null) {
			setSellerLoged(logedSeller);
			setEmail(null);
			setPass(null);
			setName(null);

			return "loginOk";
		}else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("No se ha podido acceder a la cuenta"));
			setEmail(null);
			setPass(null);
			setName(null);

			return "logedFail";
		}
	}
	
	public String cancel() {
		//PAra volver hacia atras borra los campos para que no se guarden
		setEmail(null);
		setPass(null);
		setName(null);
		setSellerLoged(null);
		return "cancel";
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
	
	public String register() {
		//Crea una cuenta nueva en caso de qeu no exista, nos lo dice el metodo createaccount, si se crea se guarda
		BLFacade facade=BLFacadeBean.getBusinessLogic();
		if(email==""||email==null||!email.contains("@")) {
			FacesContext.getCurrentInstance().addMessage("form:email", new FacesMessage("El email ha de tener un @"));
			return"";
		}
		int r=facade.createAccount(email, name, pass, true);
		if(r!=0) {
			User s=new User(email);
			s.setEmail(email);
			s.setPassword(pass);
			s.setName(name);
			setSellerLoged(s);
			setEmail(null);
			setPass(null);
			setName(null);

			return "OkNewAccount";
		}else {
			FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("No se ha podido"));
			return "";
		}
	}
}
