
package modelo;

public class Entrada {
    private int numero;
    private String estado; // "LIBRE" o "VENDIDA"

    public Entrada(int numero) {
        this.numero = numero;
        this.estado = "LIBRE";
    }

    public boolean vender() {
        if (!"VENDIDA".equals(estado)) {
            estado = "VENDIDA";
            return true;
        }
        return false;
    }

    public boolean liberar() {
        if (!"LIBRE".equals(estado)) {
            estado = "LIBRE";
            return true;
        }
        return false;
    }
    
    public int getNumero(){ return numero; }
    public String getEstado(){ return estado; }
}
