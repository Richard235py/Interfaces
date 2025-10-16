
package modelo;

import java.util.*;

public class Repositorio {
    private static Repositorio instancia = new Repositorio();
    public static Repositorio get(){ return instancia; }

    private Concierto conciertoActual;
    private List<Venta> ventas = new ArrayList<>();

    private Repositorio(){
        conciertoActual = new Concierto("RockFest", new Date());
    }

    public Concierto getConcierto(){ return conciertoActual; }
    public void addVenta(Venta v){ ventas.add(v); }
    public List<Venta> getVentas(){ return ventas; }
}
