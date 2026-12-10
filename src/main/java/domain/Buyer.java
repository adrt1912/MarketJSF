package domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

@Entity
public class Buyer extends User implements Serializable {

	//Por el serializable
	private static final long serialVersionUID = 1L;

	private float saldo;
	
	@OneToMany(fetch=FetchType.EAGER,mappedBy="buyer",cascade= {CascadeType.REMOVE,CascadeType.PERSIST})
	private List<Sale> productosComprados=new ArrayList<Sale>();
	
	public Buyer() {
		super();
	}

	public Buyer(String email, String name, String password) {
		this.setEmail(email);
		this.setName(name);
		this.setPassword(password);
		this.saldo=0.0f;
	}
	
	public Buyer(String email, String name, String password, float saldo) {
		this.setEmail(email);
		this.setName(name);
		this.setPassword(password);
		this.saldo=saldo;
	}

	
	public List<Sale> getProductosComprados() {
		return productosComprados;
	}
	
	public void addProducto(Sale s) {
		productosComprados.add(s);
	}
	
	/**
	 * This method adds a propose sale to a seller
	 * 
	 * @param title           of the sale
	 * @param description     of the sale
	 * @param status
	 * @param selling         price
	 * @param publicationDate
	 * @return Sale
	 */

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Buyer other = (Buyer) obj;
		if (getEmail() != other.getEmail())
			return false;
		return true;
	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(getEmail());
	}

	public float getSaldo() {
		return saldo;
	}

	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}

	public void removeSale(Sale s) {
		productosComprados.remove(s);
	}
	
}
