package businessLogic;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;
import javax.jws.WebMethod;

import dataAccess.HibernateDataAccess;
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
	 private static final int baseSize = 160;

		private static final String basePath="src/main/resources/images/";
	HibernateDataAccess dbManager;

	public BLFacadeImplementationHibernate()  {		
		System.out.println("Creating BLFacadeImplementationHibernate instance");
		dbManager=new HibernateDataAccess();		
	}
	
    public BLFacadeImplementationHibernate(HibernateDataAccess da)  {
		System.out.println("Creating BLFacadeImplementation instance with DataAccess parameter");
		dbManager=da;		
	}
    
	/**
	 * {@inheritDoc}
	 */
   @WebMethod
	public Sale createSale(String title, String description,int status, float price, Date pubDate, String sellerEmail, File file) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException {
		Sale product=dbManager.createSale(title, description, status, price, pubDate, sellerEmail, file);
		return product;
   };
	
   /**
    * {@inheritDoc}
    */
	@WebMethod 
	public List<Sale> getSales(String desc){
		List<Sale>  rides=dbManager.getSales(desc);
		return rides;
	}
	
	
	public List<Sale> getPublishedSalesByEmail(String email, boolean igual){
		   
		   return dbManager.getPublishedSalesByEmail(email, igual);
	}
	/**
	    * {@inheritDoc}
	    */
		@WebMethod 
		public List<Sale> getPublishedSales(String desc, Date pubDate) {
			List<Sale>  rides=dbManager.getPublishedSales(desc,pubDate);
			return rides;
		}
	/**
	    * {@inheritDoc}
	    */
	@WebMethod public BufferedImage getFile(String fileName) {
		return dbManager.getFile(fileName);
	}

	/**
	 * {@inheritDoc}
	 */
    @WebMethod	
	 public void initializeBD(){
		dbManager.initializeDB();
	}
    /**
	 * {@inheritDoc}
	 */
    @WebMethod public Image downloadImage(String imageName) {
        File image = new File(basePath+imageName);
        try {
            return ImageIO.read(image);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    //Metodos del proyecto del año asado
    
    @WebMethod
    public Seller isLogged(String email, String password) {
        User u = dbManager.browseUser(email);
        if (u instanceof Seller && u.checkLogin(password)) {
            return (Seller) u;
        }
        return null;
    }
    
    
    public int createAccount(String email, String name, String pass, boolean seller) {
    	
    	int tipo;
    	int res=0;
    	User newUser;
    	
    	/*if(seller) {
    		newUser=new Seller(email,name,pass);
    		tipo=2;
    	}
    	else {
    		newUser=new Buyer(email,name,pass);
    		tipo=1;
    	}*/
    	newUser=new Seller(email,name,pass);
    	tipo=2;
    	boolean anadido = dbManager.addUser(newUser);
    	if(anadido) {
    		res=tipo;
    	}
    	
    	return res;
    }
    
    //0: no añadido; 1: buyer ; 2:seller
    public int makeLogin(String email, String password) {
    	
    	int tipo = 0;
    	User u = dbManager.browseUser(email);
    	if(u!=null) {
    		boolean exito = u.checkLogin(password);
    		if(exito) {
    			if (u instanceof Seller) {
    				tipo = 2;
    			}else {
    				tipo = 1;
    			}
    			
    		}
    	}
    	return tipo;
    }

}

