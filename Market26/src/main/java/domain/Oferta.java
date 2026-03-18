package domain;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Oferta implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // ← Es recomendable tener un ID autogenerado
    
    @ManyToOne
    @JoinColumn(name = "sale_id")
    private Sale sale;
    
    private float oferta;
    
    @ManyToOne
    @JoinColumn(name = "comprador_id")
    private Buyer comprador;  // ← ¿Quién hace la oferta?
    
    // Constructor vacío (OBLIGATORIO para JPA)
    public Oferta() {}
    
    // Constructor con parámetros
    public Oferta(Sale sale, float oferta, Buyer comprador) {
        this.sale = sale;
        this.oferta = oferta;
        this.comprador = comprador;
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Sale getSale() {
        return sale;
    }
    
    public void setSale(Sale sale) {
        this.sale = sale;
    }
    
    public float getOferta() {
        return oferta;
    }
    
    public void setOferta(float oferta) {
        this.oferta = oferta;
    }
    
    public Buyer getComprador() {
        return comprador;
    }
    
    public void setComprador(Buyer comprador) {
        this.comprador = comprador;
    }
}
