package model;

import jakarta.persistence.*;

@Entity
@Table(name="product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_prod") 
    private int idProd;

    @Column(name="nom_prod", nullable=false, length=80)
    private String nomProd;

    @ManyToOne
    @JoinColumn(name="id_cat", nullable=false)
    private Category category;

    @Column(name="stock_actual", nullable=false)
    private int stockActual;

    public int getIdProd() { return idProd; }
    public void setIdProd(int idProd) { this.idProd = idProd; }

    public String getNomProd() { return nomProd; }
    public void setNomProd(String nomProd) { this.nomProd = nomProd; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public int getStockActual() { return stockActual; }
    public void  setStockActual(int stockActual) { this.stockActual = stockActual; }
}

