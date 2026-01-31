package model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_cat") // coincide con la columna real
    private int idCat;

    @Column(name="descripcion", nullable=false, length=60)
    private String descripcion;

    @Column(name="frecuencia_compra", nullable=false, length=20)
    private String frecuenciaCompra;

    @OneToMany(mappedBy="category")
    private List<Product> products;

    public int getIdCat() { return idCat; }
    public void setIdCat(int idCat) { this.idCat = idCat; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFrecuenciaCompra() { return frecuenciaCompra; }
    public void setFrecuenciaCompra(String frecuenciaCompra) { this.frecuenciaCompra = frecuenciaCompra; }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
}
