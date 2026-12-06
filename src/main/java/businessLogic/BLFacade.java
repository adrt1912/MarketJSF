package businessLogic;

import java.awt.Image;
import java.io.File;
import java.util.Date;
import java.util.List;

import domain.Buyer;
import domain.Sale;
import domain.User;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.SaleAlreadyExistException;

/**
 * Interface that specifies the business logic.
 */
public interface BLFacade  {
	  

	/**
	 * 	 * This method creates/adds a product to a seller
	 * @param title
	 * @param description
	 * @param status
	 * @param price
	 * @param pubDate
	 * @param sellerEmail
	 * @param file
	 * @return
	 * @throws ParamNullException
	 * @throws MustBeLaterThanTodayException
	 * @throws SaleAlreadyExistException
	 */
   
	public Sale createSale(String title, String description, int status, float price, Date pubDate, String sellerEmail, File file) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException;
	
	
	/**
	 * This method retrieves the products that contain desc
	 * 
	 * @param desc the text to search
	 * @return collection of sales that contain desc 
	 */
	public List<Sale> getSales(String desc);
	
	/**
	 * 	 * This method retrieves the products that contain a desc text in a title and the publicationDate today or before
	 * @param desc the text to search
	 * @param pubDate the date  of the publication date
	 * @return collection of sales that contain desc and published before pubDate
	 */
	public List<Sale> getPublishedSales(String desc, Date pubDate);

	
	/**
	 * This method calls the data access to initialize the database with some sellers and products.
	 * It is only invoked  when the option "initialize" is declared in the tag dataBaseOpenMode of resources/config.xml file
	 */	
	public void initializeBD();
	
		
	public Image downloadImage(String imageName);
	
	/**
	 *  Este metodo devuelve una lista con las ventas realizadas por la cuenta con ese email
	 * @param email
	 * @param igual
	 * @return
	 */
	
	public List<Sale> getPublishedSalesByEmail(String email, boolean igual);
	
	/**
	 * Este metodo elimina una venta de numberId pasado como parametro y del usuario, si no es del usuario no lo borrara
	 * @param numberId
	 * @param emailUser
	 * @return si se ha podido eliminar el Sale
	 */
	public boolean deleteSale(Integer numberId,String emailUser);
	
	
	/**
	 * Compra una venta, es decir se la quita al seller y se la añade a la lista comprados del buyer
	 * @param emailBuyer
	 * @param id
	 * @return
	 */
    public int buySale(String emailBuyer,Integer id)  ;
    
	/**
	 * Crea una cuenta nueva 
	 * @param email
	 * @param name
	 * @param pass
	 * @param seller
	 * @return
	 */
	public int createAccount(String email, String name, String pass, boolean seller);

	/**
	 * Devuelve el seller que esta intentado loggearse, si existe
	 * @param email
	 * @param password
	 * @return
	 */
	public User isLogged(String email, String password);
	
	
	/**
	 * Acutaliza el saldo de un buyer a 1000
	 * @param sellerLoged
	 */
	public void updateSaldoBuyer(Buyer sellerLoged, float saldo);
	
	/**
	 * Obtiene las compras del buyer
	 * @param emailBuyer
	 * @return
	 */
	public List<Sale> getBuyedSales(String emailBuyer);

}
