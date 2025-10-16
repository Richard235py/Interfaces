
package modelo;

import java.util.ArrayList;
import java.util.List;

public class Zona {
    private String nombre;
    private int capacidad;
    private int precio;
    private List<Entrada> entradas = new ArrayList<>();

    public Zona(String nombre, int capacidad, int precio) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.precio = precio;
    }

    public boolean generarEntradas() {
        entradas.clear();
        for (int i = 1; i <= capacidad; i++) {
            entradas.add(new Entrada(i));
        }
        return true;
    }

    public Entrada[] mostrarEntrada() {
        return entradas.toArray(new Entrada[0]);
    }

    public Entrada[] venderEntrada(int numero) {
        if (numero >= 1 && numero <= entradas.size()) {
            Entrada e = entradas.get(numero - 1);
            e.vender();
        }
        return mostrarEntrada();
    }

    public String getNombre(){ return nombre; }
    public int getCapacidad(){ return capacidad; }
    public int getPrecio(){ return precio; }
}
