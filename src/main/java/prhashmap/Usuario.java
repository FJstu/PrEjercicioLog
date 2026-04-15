package prhashmap;

public class Usuario {
    private String email;
    private String clave;
    private String nombre;
    private String priapellido;
    private String segapellido;
    private int edad;
    public Usuario(String email, String clave, String nombre, String priapellido, String segapellido, int edad){
        this.email=email;
        this.clave=clave;
        this.nombre=nombre;
        this.priapellido=priapellido;
        this.segapellido=segapellido;
        this.edad=edad;
    }

    public String getEmail() {
        return email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPriapellido() {
        return priapellido;
    }

    public String getSegapellido() {
        return segapellido;
    }

    public int getEdad() {
        return edad;
    }
    public String toString (){
        return (email+":"+clave+":"+nombre+":"+priapellido+":"+segapellido+":"+edad);
    }
}
