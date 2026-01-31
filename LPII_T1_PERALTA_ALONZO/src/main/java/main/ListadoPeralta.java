package main;

import jakarta.persistence.*;
import model.Inventory;

import java.util.List;

public class ListadoPeralta {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("BD1PU");

        EntityManager em = emf.createEntityManager();

        List<Inventory> lista =
                em.createQuery("SELECT i FROM Inventory i", Inventory.class)
                        .getResultList();

        System.out.println(" LISTADO INVENTARIOS ");

        for (Inventory inv : lista) {
            System.out.println("----------------------");
            System.out.println("Inventario: " + inv.getIdInv());
            System.out.println("Fecha: " + inv.getFecha());
            System.out.println("Producto: " + inv.getProduct().getNomProd());
            System.out.println("Categoría: " +
                    inv.getProduct().getCategory().getIdCat());
            System.out.println("Costo: " + inv.getCostoIngreso());
        }

        em.close();
        emf.close();
    }
}
