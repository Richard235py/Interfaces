
package controlador;

import modelo.*;
import vista.frmPrincipal;
import java.util.Map;

public class ControladorfrmPrincipal {
    private frmPrincipal vista;
    private Repositorio repo = Repositorio.get();

    public ControladorfrmPrincipal(frmPrincipal vista){
        this.vista = vista;
        this.vista.getBtnAgregarZona().addActionListener(e -> agregarZona());
        this.vista.getBtnGenerarEntradas().addActionListener(e -> generarEntradas());
        this.vista.getBtnMostrar().addActionListener(e -> mostrar());
        this.vista.getBtnVender().addActionListener(e -> vender());
        this.vista.getBtnSalir().addActionListener(e -> salir());
    }

    public void iniciar(){
        vista.setVisible(true);
    }

    private void agregarZona(){
        String nombre = javax.swing.JOptionPane.showInputDialog(vista, "Nombre de zona:");
        if(nombre == null || nombre.isBlank()) return;
        String capStr = javax.swing.JOptionPane.showInputDialog(vista, "Capacidad:");
        String preStr = javax.swing.JOptionPane.showInputDialog(vista, "Precio:");
        try{
            int cap = Integer.parseInt(capStr);
            int pre = Integer.parseInt(preStr);
            boolean ok = repo.getConcierto().agregarZona(nombre, cap, pre);
            if(!ok) javax.swing.JOptionPane.showMessageDialog(vista, "Ya existe");
        }catch(Exception ex){
            javax.swing.JOptionPane.showMessageDialog(vista, "Datos inválidos");
        }
    }

    private void generarEntradas(){
        String zona = javax.swing.JOptionPane.showInputDialog(vista, "Zona:");
        if(zona == null) return;
        Zona z = repo.getConcierto().getZonas().get(zona);
        if(z == null){ javax.swing.JOptionPane.showMessageDialog(vista,"No existe"); return; }
        z.generarEntradas();
        javax.swing.JOptionPane.showMessageDialog(vista,"Generadas");
    }

    private void mostrar(){
        StringBuilder sb = new StringBuilder();
        sb.append("Concierto: ").append(repo.getConcierto().getNombre()).append("\n");
        for(Map.Entry<String,Zona> e : repo.getConcierto().getZonas().entrySet()){
            sb.append("Zona ").append(e.getKey()).append(" - S/").append(e.getValue().getPrecio()).append("\n");
            Entrada[] arr = e.getValue().mostrarEntrada();
            int libres = 0, vendidas = 0;
            for(Entrada en : arr){ if("LIBRE".equals(en.getEstado())) libres++; else vendidas++; }
            sb.append("Libres: ").append(libres).append("  Vendidas: ").append(vendidas).append("\n");
        }
        vista.getTxtArea().setText(sb.toString());
    }

    private void vender(){
        String zona = javax.swing.JOptionPane.showInputDialog(vista, "Zona:");
        if(zona == null) return;
        Zona z = repo.getConcierto().getZonas().get(zona);
        if(z == null){ javax.swing.JOptionPane.showMessageDialog(vista,"No existe"); return; }
        String numStr = javax.swing.JOptionPane.showInputDialog(vista, "Número de entrada:");
        try{
            int n = Integer.parseInt(numStr);
            Entrada[] before = z.mostrarEntrada();
            if(n < 1 || n > before.length){ javax.swing.JOptionPane.showMessageDialog(vista,"Fuera de rango"); return; }
            Entrada e = before[n-1];
            if(e.vender()){
                repo.addVenta(new Venta(z.getPrecio()));
                javax.swing.JOptionPane.showMessageDialog(vista,"Vendida");
            }else{
                javax.swing.JOptionPane.showMessageDialog(vista,"Ya vendida");
            }
        }catch(Exception ex){
            javax.swing.JOptionPane.showMessageDialog(vista,"Dato inválido");
        }
    }

    private void salir(){
        vista.dispose();
    }
}
