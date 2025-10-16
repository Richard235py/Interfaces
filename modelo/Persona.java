
package modelo;

public class Persona {
    private String nombres;
    private String apellidos;
    private String dni;
    private String contrasenia;
    private Tarjeta tarjeta;
    
    public Persona(String nombres, String apellidos, String dni, String contrasenia) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.dni = dni;
        this.contrasenia = contrasenia;
    }
    
    public boolean registrarTarjeta(Tarjeta t) {
        this.tarjeta = t;
        return true;
    }
    
    public boolean eliminarTarjeta() {
        this.tarjeta = null;
        return true;
    }
    
    public boolean comprar() {
        return this.tarjeta != null;
    }
    
    public boolean anularVenta() {
        return true;
    }

    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getDni() { return dni; }
    public String getContrasenia() { return contrasenia; }
}
