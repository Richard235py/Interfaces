
import controlador.ControladorfrmIngreso;
import modelo.Usuario;
import vista.frmIngreso;

public class App {
    public static void main(String[] args){
        javax.swing.SwingUtilities.invokeLater(new Runnable(){
            @Override
            public void run() {
                Usuario modelo = new Usuario("anderson", "246810");
                frmIngreso vista = new frmIngreso();
                ControladorfrmIngreso c = new ControladorfrmIngreso(vista, modelo);
                c.iniciar();
            }
        });
    }
}
