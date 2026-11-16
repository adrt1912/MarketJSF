package web.bean;

import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementation;
import dataAccess.DataAccess;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@Named("FacadeBean")
@ApplicationScoped
public class BLFacadeBean {
    private static BLFacade facadeInterface;

    public BLFacadeBean() {
        try {
            facadeInterface = new BLFacadeImplementation(new DataAccess());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static BLFacade getBusinessLogic() {
        if (facadeInterface == null) new BLFacadeBean();
        return facadeInterface;
    }
}