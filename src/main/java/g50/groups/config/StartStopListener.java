package g50.groups.config;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;

@WebListener
public class StartStopListener implements ServletContextListener {
    public static EntityManagerFactory entityManagerFactory;
    public static ValidatorFactory validatorFactory;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            entityManagerFactory = Persistence.createEntityManagerFactory("beanValidation");
            validatorFactory = Validation.buildDefaultValidatorFactory();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContextListener.super.contextDestroyed(sce);
    }
}
