package businessLogic;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import dataAccess.HibernateDataAccess;
import domain.Buyer;
import domain.Sale;
import domain.Seller;
import domain.User;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.SaleAlreadyExistException;


/**
 * It implements the business logic as a web service.
 */
public class BLFacadeImplementationHibernate  implements BLFacade {

	private static final String basePath="src/main/resources/images/";
	private HibernateDataAccess dbManager;

	public BLFacadeImplementationHibernate()  {		
		System.out.println("Creating BLFacadeImplementationHibernate instance");
		dbManager=new HibernateDataAccess();		
	}
	
    public BLFacadeImplementationHibernate(HibernateDataAccess da)  {
		System.out.println("Creating BLFacadeImplementationHibernate instance with HibernateDataAccess parameter");
		dbManager=da;		
	}
    
	
	public Sale createSale(String title, String description,int status, float price, Date pubDate, String sellerEmail, File file) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException {
		Sale product=dbManager.createSale(title, description, status, price, pubDate, sellerEmail, file);
		return product;
   }
	
	public List<Sale> getSales(String desc){
		List<Sale>  sales=dbManager.getSales(desc);
		return sales;
	}
	
	
	public List<Sale> getPublishedSalesByEmail(String email, boolean igual){
		   
		return dbManager.getPublishedSalesByEmail(email, igual);
	}

	public List<Sale> getPublishedSales(String desc, Date pubDate) {
		List<Sale>  sales=dbManager.getPublishedSales(desc,pubDate);
		return sales;
	}
		
	public boolean deleteSale(Integer numberId,String emailUser) {
		return dbManager.deleteSale(numberId,emailUser);
	}
		
	public BufferedImage getFile(String fileName) {
		return dbManager.getFile(fileName);
	}

	public void initializeBD(){
		dbManager.initializeDB();
	}
    
     public Image downloadImage(String imageName) {
        File image = new File(basePath+imageName);
        try {
            return ImageIO.read(image);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

     
     public int buySale(String emailBuyer,Integer id) {
    	 return dbManager.buySale(emailBuyer, id); 
     }
  
     
     //Metodos del proyecto del año asado
   
    public User isLogged(String email, String password) {
        User u = dbManager.browseUser(email);
        if (u instanceof Seller && u.checkLogin(password)) {
            return  u;
        }else if (u instanceof Buyer && u.checkLogin(password)) {
        	return u;
        }
        return null;
    }
    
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

    
    public void updateSaldoBuyer(Buyer sellerLoged) {
    	dbManager.updateSaldoBuyer(sellerLoged);
    }
    
    //Obtiene las compras del buyer
	public List<Sale> getBuyedSales(String emailBuyer){
		return dbManager.getBuyedSales(emailBuyer);
	}
}

