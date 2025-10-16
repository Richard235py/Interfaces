
package modelo;

public class Usuario {
    private String login;
    private String password;

    public Usuario(String login, String password){
        this.login = login;
        this.password = password;
    }

    public boolean validar(String u, String p){
        return login.equals(u) && password.equals(p);
    }
}
