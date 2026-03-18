package domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlIDREF;

@XmlAccessorType(XmlAccessType.FIELD)
@Entity
@DiscriminatorValue("BUYER")  // ← AÑADIR
public class Buyer extends User {
    
    @XmlIDREF
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    private List<Sale> sales = new ArrayList<Sale>();

    public Buyer() {
        super();
    }

    public Buyer(String usuario, String contraseña) {
        super(usuario, contraseña);  // ← LLAMAR AL CONSTRUCTOR PADRE
    }
    
    public String toString(){
        return getUsuario() + ";" + getContraseña() + sales;  // ← USAR GETTERS
    }
    
    public String getUsuario() {
        return super.getUsuario();  // ← GETTER DEL PADRE
    }

    public void setUsuario(String usuario) {
        super.setUsuario(usuario);  // ← SETTER DEL PADRE
    }

    public String getContraseña() {
        return super.getContraseña();  // ← GETTER DEL PADRE
    }

    public void setContraseña(String contraseña) {
        super.setContraseña(contraseña);  // ← SETTER DEL PADRE
    }
    
    public List<Sale> getSales() {
        return sales;
    }
    
    public void setSales(List<Sale> sales) {
        this.sales = sales;
    }
}
