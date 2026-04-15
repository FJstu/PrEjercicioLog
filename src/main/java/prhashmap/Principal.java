package prhashmap;

import java.io.*;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utilidades.UtilidadesES;


public class Principal {
    UtilidadesES utilidadesES;
    Menu menu;
    OpcionesMenu opcionesMenu;
    Procesos procesos;

    private static final Logger LOG = LogManager.getLogger();
    private final int SALIR;
    public Principal(){
        utilidadesES = new UtilidadesES(new BufferedReader(new InputStreamReader(System.in)), System.out);
        
        opcionesMenu = new OpcionesMenu();
        opcionesMenu.add("Nuevo usuario");
        opcionesMenu.add("Listar USUARIOS");
        opcionesMenu.add("Salir");
        
        menu = new Menu(opcionesMenu, utilidadesES);
        procesos = new Procesos(utilidadesES);
        SALIR = opcionesMenu.size();

    }
    public static void main(String[] args) {
        LOG.info("Se inicia la Aplicacion");
        Principal principal = new Principal();
        try {
            principal.ejecutar();
        } catch (IOException e) {
            LOG.fatal("Error de E/S. Se detendrá la aplicacion");
        }
        LOG.info("Finaliza la ejecucion de la Aplicacion");
    }

    private void ejecutar() throws IOException {
        int opcion= 0;
        do {
            menu.presentaMenu();
            try {
                opcion = menu.leeOpcMenu("Introduzca una opcion: ");
                procesos.ejecutarOpc(opcion);
            } catch (NumberFormatException nfe) {
                LOG.warn("Error al introducir la opcion.");
            }
            
       } while (opcion != SALIR);
    }
}
