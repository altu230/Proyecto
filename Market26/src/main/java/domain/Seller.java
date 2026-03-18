package domain;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlIDREF;

@XmlAccessorType(XmlAccessType.FIELD)
@Entity
@DiscriminatorValue("SELLER")  // ← AÑADIR
public class Seller extends User {
    
    @XmlIDREF
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    private List<Sale> sales = new ArrayList<Sale>();

    public Seller() {
        super();
    }

    public Seller(String usuario, String contraseña) {
        super(usuario, contraseña);  // ← LLAMAR AL CONSTRUCTOR PADRE
    }
    
    public String toString(){
        return getUsuario() + ";" + getContraseña() + sales;  // ← USAR GETTERS
    }
    
    public Sale addSale(String title, String description, int status, float price, Date pubDate, File file) {
        Sale sale = new Sale(title, description, status, price, pubDate, file, this);
        sales.add(sale);
        return sale;
    }
    
    public boolean doesSaleExist(String title) {
        for (Sale s : sales)
            if (s.getTitle().compareTo(title) == 0)
                return true;
        return false;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Seller other = (Seller) obj;
        return getUsuario().equals(other.getUsuario());  // ← COMPARAR CON GETTERS
    }
    
    // Getter para sales
    public List<Sale> getSales() {
        return sales;
    }
    
    public void setSales(List<Sale> sales) {
        this.sales = sales;
    }
}
