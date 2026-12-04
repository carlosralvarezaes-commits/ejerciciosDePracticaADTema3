/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dam.accesodatos.vista;

import dam.accesodatos.datos.configuracion.HibernateUtil;
import org.hibernate.Session;



/**
 *
 * @author carlos.raul.alvareza
 */


public class PruebaHibernate {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try (Session ses = HibernateUtil.abrirSesion()) {
            String version = ses.createNativeQuery("SELECT VERSION()", String.class)
                    .getSingleResult();
            System.out.println("Conectado a MySQL " + version);
        } finally {
            HibernateUtil.cerrar();
        }
    }
    
}
