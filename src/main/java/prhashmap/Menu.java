package prhashmap;

import java.io.IOException;

import utilidades.UtilidadesES;

public class Menu {
    OpcionesMenu opcionesMenu;
    UtilidadesES utilidadesES;
    Menu(OpcionesMenu opcionesMenu, UtilidadesES utilidadesES) {
        this.opcionesMenu = opcionesMenu;
        this.utilidadesES = utilidadesES;
    }

    void presentaMenu() {
        int indice = 1;
        for (String opcion: opcionesMenu) {
            utilidadesES.mostrarln(indice+ " "+opcion);
            indice++;
        }
    }

    int leeOpcMenu(String texto) throws IOException, NumberFormatException {
        int opc;
        opc = Integer.parseInt(utilidadesES.pideCadena(texto));
        return opc;
    }
}
