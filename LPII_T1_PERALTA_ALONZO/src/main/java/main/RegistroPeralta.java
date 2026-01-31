package main;

import jakarta.persistence.*;
import model.*;

import java.util.Date;
import java.util.Scanner;

public class RegistroPeralta {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("BD1PU");
        EntityManager em = emf.createEntityManager();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("REGISTRO INVENTARIO");

            System.out.print("ID Producto: ");
            int idProd = sc.nextInt();
            sc.nextLine();

            Product prod = em.find(Product.class, idProd);

            if (prod == null) {
                System.out.println("Producto no existe");
                return;
            }

            System.out.print("Costo ingreso: ");
            double costo = sc.nextDouble();
            sc.nextLine();

            System.out.print("Motivo ingreso: ");
            String motivo = sc.nextLine();

            Inventory inv = new Inventory();

            inv.setFecha(new Date());   // ✅ ESTA ES LA LÍNEA CORRECTA
            inv.setProduct(prod);
            inv.setCostoIngreso(costo);
            inv.setMotivoIngreso(motivo);
            inv.setEstado(1);

            em.getTransaction().begin();
            em.persist(inv);
            em.getTransaction().commit();

            System.out.println("Registro exitoso");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
            sc.close();
        }
    }
}
