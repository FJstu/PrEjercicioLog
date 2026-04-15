package prhashmap;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import java.util.Collection;
import java.util.HashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utilidades.UtilidadesES;

public class Procesos {
    UtilidadesES utilidadesES;
    private HashMap<String, Usuario> usuarios;
    private Logger log;

    Procesos(UtilidadesES utilidadesES) {
        this.utilidadesES = utilidadesES;
        usuarios = new HashMap<String, Usuario>();
        log = LogManager.getLogger();
    }

    void ejecutarOpc(int opc) throws IOException {
        switch (opc) {
        case 1:
            nuevoUsuario();
            break;
        case 2:
            mostrarUsuarios();
            break;
        case 3:
            finalizar();
            break;
        default:
            ejecutarNada();
        }
    }

    private void nuevoUsuario() throws IOException {
        String email = null;
        Usuario usuario = null;

        email = validarEmail();
        try {
            usuario = pedirDatos(email);
            usuarios.put(email, usuario);
            log.info("Se ha agregado un usuario");
        } catch (IOException ioe) {
            throw ioe;
        } catch (NumberFormatException nfe) {
            log.warn("HAS INTRODUCIDO LETRAS EN VEZ DE NUMEROS");
        } catch (Exception e) {
            log.error("ERROR NO SE HA PODIDO CREAR EL USUAIRO");
        }


    }

    private void mostrarUsuarios() {
        if(usuarios.size()==0) {
            utilidadesES.mostrarln("NO HAY NINGUN USUARIO TODAVIA");
        } else {
            for (Usuario usuario : usuarios.values()) {
                this.utilidadesES.mostrarln(usuario);
            } 
        }
    }

    private void finalizar() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("solicitudes.txt"));
            for (Usuario usuario : usuarios.values()) {
                bw.write(usuario.toString());
                bw.newLine();
            }
            log.info("Se ha guardado el archivo solicitudes.txt");
            bw.close();
        } catch (IOException e) {
            log.error("Lo sentimos. No se han podido guardar los datos.");
        }

    }

    private void ejecutarNada() {
        log.warn("La opción introducida no tiene un proceso asociado");
    }

    private boolean existeemail(String email) {
        return usuarios.containsKey(email);
    }

    private String validarEmail() throws IOException {
        String email = "";

        email = utilidadesES.pideCadena("Introduce el email: ");

        while (existeemail(email)){
            log.warn("El email ya existe");
            email = utilidadesES.pideCadena("Introduce el email: ");
        }
        return email;
    }

    private Usuario pedirDatos(String email) throws IOException, NumberFormatException, Exception {
        String nombre = null;
        String priApellido = null;
        String seguApellido = null;
        int edad = 0;
        String clave = null;
        Usuario usuario = null;


        nombre = utilidadesES.pideCadena("Introduce el nombre: ");
        priApellido = utilidadesES.pideCadena("Introduce el 1º apellido: ");
        seguApellido = utilidadesES.pideCadena("Introduce el 2º apellido: ");
        edad = utilidadesES.leeEntero("Introduce la edad: ", 3);
        clave = utilidadesES.pideCadena("Introduce la clave: ");
        usuario = new Usuario(email, clave, nombre, priApellido, seguApellido, edad);


        return usuario;
    }
}
