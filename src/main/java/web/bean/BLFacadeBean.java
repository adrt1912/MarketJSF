package web.bean;

import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementationHibernate;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

//Creo que no es necesario, ya que solo acceden a este los otros beans, no las vistas, por si acaso
@Named("FacadeBean")
@ApplicationScoped
/**
 * Bean de acceso a la BD y a la fachada
 */
public class BLFacadeBean {
    private static BLFacade facadeInterface;

    //Es un singletone, solo puede haber una instancia de este
    private BLFacadeBean() {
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