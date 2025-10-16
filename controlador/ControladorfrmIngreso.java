
package controlador;

import modelo.Usuario;
import vista.frmIngreso;
import vista.frmPrincipal;

public class ControladorfrmIngreso {
    private frmIngreso vista;
    private Usuario modelo;

    public ControladorfrmIngreso(frmIngreso vista, Usuario modelo){
        this.vista = vista;
        this.modelo = modelo;
        this.vista.getBtnIngresar().addActionListener(e -> onIngresar());
    }

    private void onIngresar(){
        String u = this.vista.getTxtUsuario().getText();
        String p = new String(this.vista.getTxtClave().getPassword());
        if(modelo.validar(u,p)){
            this.vista.dispose();
            frmPrincipal v = new frmPrincipal();
            ControladorfrmPrincipal c = new ControladorfrmPrincipal(v);
            c.iniciar();
        }else{
            javax.swing.JOptionPane.showMessageDialog(vista, "Credenciales incorrectas");
        }
    }

    public void iniciar(){
        this.vista.setVisible(true);
    }
}
