package domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
//La he traido por si acaso, por si se hace lo de buyer y seller separarlos 
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class User {

@Id
	private String email;
	private String name;
	private String password;

	public User(String email) {
		this.email = email;
	}

	public User() {}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String toString() {
		return email + ";" + name;
	}

	public boolean checkLogin(String password) {
		return this.password.equals(password);
	}
	


}
