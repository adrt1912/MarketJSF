package web.bean;

import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementationHibernate;
import dataAccess.HibernateDataAccess;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@Named("FacadeBean")
@ApplicationScoped
/**
 * Bean de acceso a la BD y a la fachada
 */
public class BLFacadeBean {
    private static BLFacade facadeInterface;

    public BLFacadeBean() {
        try {
        	if(facadeInterface==null) {
            facadeInterface = new BLFacadeImplementationHibernate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static BLFacade getBusinessLogic() {
        if (facadeInterface == null) new BLFacadeBean();
        return facadeInterface;
    }
}