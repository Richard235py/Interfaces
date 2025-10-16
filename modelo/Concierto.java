
package modelo;

import java.util.LinkedHashMap;
import java.util.Map;

public class Concierto {
    private String nombre;
    private java.util.Date fecha;
    private Map<String, Zona> zonas = new LinkedHashMap<>();

    public Concierto(String nombre, java.util.Date fecha) {
        this.nombre = nombre;
        this.fecha = fecha;
    }

    public boolean agregarZona(String nombre, int capacidad, int precio) {
        if (!zonas.containsKey(nombre)) {
            zonas.put(nombre, new Zona(nombre, capacidad, precio));
            return true;
        }
        return false;
    }

    public boolean eliminarZona(String nombre) {
        return zonas.remove(nombre) != null;
    }
    
    public Map<String,Zona> getZonas(){ return zonas; }
    public String getNombre(){ return nombre; }
    public java.util.Date getFecha(){ return fecha; }
}
