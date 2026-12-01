package domain;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;



@Entity
public class Seller extends User implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	@OneToMany(fetch=FetchType.EAGER,mappedBy="seller",cascade=CascadeType.PERSIST)
	private List<Sale> sales=new ArrayList<>();

	public Seller() {
		super();
	}

	public Seller(String email,String name) {
		setEmail(email);
		setName(name);
	}
	
	public Seller(String email, String name,String pass) {
		setEmail(email);
		setName(name);
		setPassword(pass);
	}
	
	
	/*public String getEmail() {
		return email; 	 
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	*/

	
	
	public String toString(){
		return getEmail()+";"+getName()+sales;
	}
	
	/**
	 * This method creates/adds a sale to a seller
	 * 
	 * @param title of the sale
	 * @param description of the sale
	 * @param status 
	 * @param selling price
	 * @param publicationDate
	 * @return Sale
	 */
	
	


	public Sale addSale(String title, String description, int status, float price,  Date pubDate, File file)  {
		
		Sale sale=new Sale(title, description, status, price,  pubDate, file, this);
		sale.setSeller(this);
        sales.add(sale);
        return sale;
	}
	/**
	 * This method checks if the ride already exists for that driver
	 * 
	 * @param from the origin location 
	 * @param to the destination location 
	 * @param date the date of the ride 
	 * @return true if the ride exists and false in other case
	 */
	
	
	public boolean doesSaleExists(String title) {
		for (Sale s:sales)
			if ( s.getTitle().compareTo(title)==0 )
			 return true;
		return false;
	}
		
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Seller other = (Seller) obj;
		if (getEmail() != other.getEmail())
			return false;
		return true;
	}

	/*public boolean doesSaleExist(String title, String description, int status, float price, Date pubDate) {
		// TODO Auto-generated method stub
		return true;
	}*/

	public Sale removeSale (String title, String description) {return null;}
	
	
}
