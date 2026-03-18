package domain;

import javax.persistence.*;
import java.io.File;
import java.util.Date;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)  // ← AÑADIR
@DiscriminatorColumn(name = "user_type")               // ← AÑADIR
public class User {
    
    @Id
    private String usuario;
    private String contraseña;
    
    // El campo tipo lo podemos obtener del discriminador
    
    public User() {}
    
    public User(String usuario, String contraseña) {
        this.usuario = usuario;
        this.contraseña = contraseña;
    }
    
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    public String toString(){
        return usuario + ";" + contraseña;
    }
}
