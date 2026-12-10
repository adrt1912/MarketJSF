package businessLogic;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import dataAccess.HibernateDataAccess;
import domain.Buyer;
import domain.Sale;
import domain.Seller;
import domain.User;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.SaleAlreadyExistException;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.Part;


/**
 * It implements the business logic as a web service.
 */
public class BLFacadeImplementationHibernate  implements BLFacade {

	private HibernateDataAccess dbManager;

	public BLFacadeImplementationHibernate()  {		
		System.out.println("Creating BLFacadeImplementationHibernate instance");
		dbManager=new HibernateDataAccess();		
	}
	
    public BLFacadeImplementationHibernate(HibernateDataAccess da)  {
		System.out.println("Creating BLFacadeImplementationHibernate instance with HibernateDataAccess parameter");
		dbManager=da;		
	}
    
	//Crea una venta, guardando el archivo de la foto si no existe
	public Sale createSale(String title, String description,int status, float price, Date pubDate, String sellerEmail, Part file) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException {
		
		if(file!=null&&file.getSize()!=0) {
			//Los archivos que accede jsf son esta ruta
			try {
				String rutaCarpeta = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/resources/images");

				//Crea la carpte si no existe
				File carpeta = new File(rutaCarpeta);
				if (!carpeta.exists()) {
					carpeta.mkdirs();
				}

				//Le da nombre aleatorio y que no coincida con otro nombre y lo añade, se usa UUID ya que aun no podemos usar el id de la venta, ya que no se ha creado aun
				String nombreArchivo = "sale_" +UUID.randomUUID() + ".png";
				File archivoDeCrear = new File(carpeta, nombreArchivo);
		
				file.write(archivoDeCrear.getAbsolutePath());
				Sale product=dbManager.createSale(title, description, status, price, pubDate, sellerEmail, archivoDeCrear);
				return product;
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				Sale product=dbManager.createSale(title, description, status, price, pubDate, sellerEmail, null);
				return product;
			}	
		}
		else {
			Sale product=dbManager.createSale(title, description, status, price, pubDate, sellerEmail, null);
			return product;
		}
   }
	
	//Obtiene las ventas aplicando el filtro desc
	public List<Sale> getSales(String desc){
		List<Sale>  sales=dbManager.getSales(desc);
		return sales;
	}
	
	//Obtiene las ventas del usuario o no , segun el parametro igual
	public List<Sale> getPublishedSalesByEmail(String email, boolean igual){
		return dbManager.getPublishedSalesByEmail(email, igual);
	}

	//Elimina una venta, recibe el id y el email
	public boolean deleteSale(int numberId,String emailUser) {
		return dbManager.deleteSale(numberId,emailUser);
	}

	//Inicia la bd
	public void initializeBD(){
		dbManager.initializeDB();
	}
   
	//Un comprador compra una venta
     public int buySale(String emailBuyer,int id) {
    	 return dbManager.buySale(emailBuyer, id); 
     }
     
     //Comprueba si existe la cuenta y su contraseña
    public User isLogged(String email, String password) {
        User u = dbManager.browseUser(email);
        if (u instanceof Seller && u.checkLogin(password)) {
            return  u;
        }else if (u instanceof Buyer && u.checkLogin(password)) {
        	return u;
        }
        return null;
    }
    
    //Crea una cuenta
    public int createAccount(String email, String name, String pass, boolean seller) {
    	int tipo;
    	int res=0;
    	User newUser;
    	
    	if(seller) {
    		newUser=new Seller(email,name,pass);
    		tipo=2;
    	}
    	else {
    		newUser=new Buyer(email,name,pass);
    		tipo=1;
    	}
    	
    	boolean anadido = dbManager.addUser(newUser);
    	if(anadido) {
    		res=tipo;
    	}
    	return res;
    }

    //Actualiza el saldo del buyer a la cantidad pedida
    public void updateSaldoBuyer(Buyer sellerLoged, float saldo) {
    	dbManager.updateSaldoBuyer(sellerLoged,saldo,0);
    }
    
    //Obtiene las compras del buyer
	public List<Sale> getBuyedSales(String emailBuyer){
		return dbManager.getBuyedSales(emailBuyer);
	}
	
	//Para eliminar una cuenta
	public boolean deleteAccount(String email) {
		return dbManager.deleteAccount(email);
	}
	
}

