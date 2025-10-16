
package modelo;

import java.util.Date;

public class Venta {
    private Date fecha;
    private int monto;

    public Venta(int monto) {
        this.fecha = new Date();
        this.monto = monto;
    }

    public boolean anular() {
        return true;
    }

    public int getMonto(){ return monto; }
    public Date getFecha(){ return fecha; }
}
