package dataAccess;

import java.io.File;
import java.util.Date;
import java.util.List;

import businessLogic.JPAUtil;
import configuration.UtilDate;
import domain.Buyer;
import domain.Sale;
import domain.Seller;
import domain.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class HibernateDataAccess {

	public HibernateDataAccess() {
		initializeDB();
	}

	/**
	 * Inicializa la bd guardando datos, si es que no existen
	 */
	public void initializeDB() {

		EntityManager em = JPAUtil.getEntityManager();
		em.getTransaction().begin();

		try {

			// Create products
			Date today = UtilDate.trim(new Date());

			// Se comprueba si ya estan, si no lo estan se crean
			if (browseUser("seller1@gmail.com") == null) {
				Seller seller1 = new Seller("seller1@gmail.com", "Aitor Fernandez", "1234");

				seller1.addSale("futbol baloia", "oso polita, gutxi erabilita", 1, 2, today, null);
				seller1.addSale("salomon mendiko botak", "44 zenbakia, 3 ateraldi", 2, 2, today, null);
				seller1.addSale("samsung 42\" telebista", "berria, erabili gabe", 1, 1, today, null);

				em.persist(seller1);
			}

			if (browseUser("seller2@gmail.com") == null) {
				Seller seller2 = new Seller("seller2@gmail.com", "Ane Gaztañaga", "1234");
				seller2.addSale("imac 27", "7 urte, dena ondo dabil", 1, 200, today, null);
				seller2.addSale("iphone 17", "oso gutxi erabilita", 2, 400, today, null);
				seller2.addSale("orbea mendiko bizikleta", "29\" 10 urte, mantenua behar du", 3, 225, today, null);
				seller2.addSale("polar kilor erlojua", "Vantage M, ondo dago", 3, 30, today, null);

				em.persist(seller2);
			}

			if (browseUser("seller3@gmail.com") == null) {
				Seller seller3 = new Seller("seller3@gmail.com", "Test Seller", "1234");
				seller3.addSale("sukaldeko mahaia", "1.8*0.8, 4 aulkiekin. Prezio finkoa", 3, 45, today, null);

				em.persist(seller3);
			}

			em.getTransaction().commit();
			System.out.println("Db initialized");
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	/**
	 * Crea una Sale, creando un objeto, estableciendo sus valores y luego
	 * guardandolo en la BD
	 * 
	 * @param title
	 * @param description
	 * @param status
	 * @param price
	 * @param pubDate
	 * @param sellerEmail
	 * @param file
	 * @return la sale creada
	 */

	public Sale createSale(String title, String description, int status, float price, Date pubDate, String sellerEmail, File file) {

		EntityManager em = JPAUtil.getEntityManager();

		try {

			em.getTransaction().begin();
			User u=em.find(User.class, sellerEmail);
			if(u instanceof Seller) {
				Sale newSale = new Sale();
				newSale.setTitle(title);
				newSale.setDescription(description);
				newSale.setStatus(status);
				newSale.setPrice(price);
				newSale.setPublicationDate(pubDate);
				if(file!=null)newSale.setFileName(file.getName());
				else newSale.setFileName(null);
				newSale.setSeller((Seller) browseUser(sellerEmail));

				em.persist(newSale);

				em.getTransaction().commit();
				return newSale;
			}else {
				return null;
			}
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
			return null;
		} finally {
			em.close();
		}
	}

	/**
	 * Devuelve una lista de Sales que contienen el parámetro desc en el titulo
	 * 
	 * @param desc
	 * @return la lista de Sales encontrada
	 */
	public List<Sale> getSales(String desc) {

		EntityManager em = JPAUtil.getEntityManager();
		try {

			TypedQuery<Sale> tipedQuery = em.createQuery(" select s from Sale s where s.title like :desc and s.seller is not null", Sale.class);
			tipedQuery.setParameter("desc", "%" + desc + "%");
			List<Sale> listaResult = tipedQuery.getResultList();
			return listaResult;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} finally {
			em.close();
		}
	}

	/**
	 * Devuelve la lista de Sales que estan publicadas y que contienen el parametro
	 * desc en el titulo
	 * 
	 * @param desc
	 * @param pubDate
	 * @return lista de sales encontrada y publicada
	 */

	public List<Sale> getPublishedSales(String desc, Date pubDate) {

		EntityManager em = JPAUtil.getEntityManager();
		try {

			em.getTransaction().begin();
			TypedQuery<Sale> tipedQuery = em.createQuery("select s from Sale s where s.title like :desc and s.pubDate>=:pubDate and s.seller is not null",
					Sale.class);
			tipedQuery.setParameter("desc", "%" + desc + "%");
			tipedQuery.setParameter("pubDate", pubDate);

			List<Sale> listaResult = tipedQuery.getResultList();
			em.getTransaction().commit();
			return listaResult;

		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			return null;
		} finally {
			em.close();
		}
	}

	/**
	 * Obtiene la lista de Sales publicada o no por ese email, segun el parametro
	 * igual
	 * 
	 * @param email
	 * @param igual
	 * @return
	 */

	public List<Sale> getPublishedSalesByEmail(String email, boolean dueno) {

		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			TypedQuery<Sale> tipedQuery;
			if (dueno) {
				tipedQuery = em.createQuery("select s from Sale s where s.seller.email = :email ", Sale.class);
				tipedQuery.setParameter("email", email);
			} else {
				tipedQuery = em.createQuery("select s from Sale s where s.seller.email != :email ", Sale.class);
				tipedQuery.setParameter("email", email);
			}
			List<Sale> listaResult = tipedQuery.getResultList();
			em.getTransaction().commit();
			return listaResult;

		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			return null;
		} finally {
			em.close();
		}
	}

	/**
	 * Borra una sale por id, primero la busca y luego la borra
	 * 
	 * @param id
	 * @param emailUser
	 * @return booleano de si se ha podido
	 */
	public boolean deleteSale(Integer id, String emailUser) {

		EntityManager em = JPAUtil.getEntityManager();

		try {
			em.getTransaction().begin();

			if (id != null && emailUser != null) {

				// Se busca tanto el seller como la sale a borrar
				Seller seller = em.find(Seller.class, emailUser);
				Sale saleABorrar = em.find(Sale.class, id);
				Buyer buyerDueño=em.find(Buyer.class, emailUser);

				// Se comprueba que los parametros son correctos y que la sale es del seller que
				// lo borra
				if (seller != null && saleABorrar != null && emailUser.equals(saleABorrar.getSeller().getEmail())) {

					// Si es asi lo borra de la lista de seller y de la bd
					seller.removeSale(saleABorrar);
					em.remove(saleABorrar);
					em.getTransaction().commit();
					return true;
					//Igual es una compra, tambien se pueden borrar
				}else if(buyerDueño!=null && saleABorrar!=null && emailUser.equals(saleABorrar.getBuyer().getEmail())) {
					buyerDueño.removeSale(saleABorrar);
					em.remove(saleABorrar);
					em.getTransaction().commit();
					return true;
				}

			}
			
			// Si llega aqui es que no se ha podido borrar el sale
			em.getTransaction().rollback();
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			return false;
		} finally {
			em.close();
		}
	}

	/**
	 * Compra una venta en caso de que tenga dinero, se la quita al seller y lo añade al buyer
	 * @param emailBuyer
	 * @param id
	 * @return devuelve 1 si ha ido todo bien, 0 si no tiene saldo y -1 otro error
	 */
	public int buySale(String emailBuyer,Integer id) {
		
		EntityManager em=JPAUtil.getEntityManager();
		
		try {
			
			em.getTransaction().begin();
			
			Sale salecomprar=em.find(Sale.class, id);
			Buyer buyercomprador=em.find(Buyer.class, emailBuyer);
			
			if(salecomprar!=null &&buyercomprador!=null) {
				float precio=salecomprar.getPrice();
				float saldoBuyer=buyercomprador.getSaldo();
				
				//Si no tiene saldo no se hace
				if(precio>saldoBuyer) {
					em.getTransaction().rollback();
					return 0;
				}
				
				//Si llega aqui es que si tiene saldo y hace la operación
				salecomprar.getSeller().removeSale(salecomprar);
				salecomprar.setSeller(null);

				salecomprar.setBuyer(buyercomprador);
				buyercomprador.addProducto(salecomprar);
				updateSaldoBuyer(buyercomprador,0,salecomprar.getPrice());
				
				em.getTransaction().commit();
				return 1;
			}
			em.getTransaction().rollback();
			
		}catch(Exception e) {
			if(em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
			return -1;
		}finally {
			em.close();
		}
		return -1;
	}
	
	/**
	 * Obtiene las compras del buyer
	 * @param emailBuyer
	 * @return la lista de sales
	 */
	
	public List<Sale> getBuyedSales(String emailBuyer){
		EntityManager em=JPAUtil.getEntityManager();
		try {
			
			em.getTransaction().begin();
			TypedQuery <Sale> query =em.createQuery("select s from Sale s where :emailBuyer=s.buyer.email",Sale.class);
			query.setParameter("emailBuyer", emailBuyer);
			List<Sale> resultList=query.getResultList();
			em.getTransaction().commit();

			return resultList;
			
		}catch(Exception e) {
			e.printStackTrace();
			if(em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			return null;
		}finally {
			em.close();
		}
	}
	
	/**
	 * Obtiene el usuario que se busca por el email
	 * 
	 * @param email
	 * @return el user
	 */

	public User browseUser(String email) {

		EntityManager em = JPAUtil.getEntityManager();
		try {
			User userEncontrado=em.find(User.class, email);
			return userEncontrado;

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} finally {
			em.close();
		}
	}

	/**
	 * Crea un usuario nuevo en la bd, recibiendo un usuario
	 * 
	 * @param newUser
	 * @return booleano de si se ha podido crear
	 */
	public boolean addUser(User newUser) {

		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();

			em.persist(newUser);
			em.getTransaction().commit();

			return true;

		} catch (Exception e) {
			e.printStackTrace();
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			return false;
		} finally {
			em.close();
		}
	}
	
	/**
	 * Actualiza el saldo del Buyer sumando y restando los parametros
	 * @param sellerLoged
	 */
	
	public void updateSaldoBuyer(Buyer buyer, float saldoSum,float saldoRest) {
		EntityManager em=JPAUtil.getEntityManager();
		
		try {
			em.getTransaction().begin();
			Buyer buyerBd=em.find(Buyer.class,buyer.getEmail());
			float saldo=buyer.getSaldo();
			buyer.setSaldo(saldo+saldoSum-saldoRest);
			buyerBd.setSaldo(saldo+saldoSum-saldoRest);
			em.getTransaction().commit();
		}catch(Exception e) {
			e.printStackTrace();
			em.getTransaction().rollback();
		}finally {
			em.close();
		}
	}
}
