package dam.accesodatos.datos.configuracion;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory = crearSessionFactory();

    private static SessionFactory crearSessionFactory() {
        try {
// configure() lee hibernate.cfg.xml del classpath
            return new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Error al crear la SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static Session abrirSesion() {
        return sessionFactory.openSession();
    }

    public static void cerrar() {
        sessionFactory.close();
    }
}
