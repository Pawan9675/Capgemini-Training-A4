package com.gal;

import java.sql.Date;
import java.util.List;

import com.gal.model.Item;
import com.gal.model.Supplier;
import com.gal.model.Supply;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class EntityManagerFactoryProvider {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("supply_db_pu");
		EntityManager em = emf.createEntityManager();

		em.getTransaction().begin();

		Supplier s1 = new Supplier(1, "Rajan enterprices", 4.5, "Delhi");
		Supplier s2 = new Supplier(2, "Indian supply", 3.4, "Gurugram");
		em.persist(s1);
		em.persist(s2);

		Item i1 = new Item(1, "Tomato", "Veg");
		Item i2 = new Item(2, "Onion", "Veg");
		Item i3 = new Item(3, "Sugar", "Groc");
		em.persist(i1);
		em.persist(i2);
		em.persist(i3);

		Supply sp1 = new Supply(1, Date.valueOf("2019-03-03"), 36.0, 50);
		sp1.setSupplier(s1);
		sp1.setItem(i2);
		em.persist(sp1);

		Supply sp2 = new Supply(2, Date.valueOf("2019-05-05"), 10.0, 45);
		sp2.setSupplier(s1);
		sp2.setItem(i3);
		em.persist(sp2);

		Supply sp3 = new Supply(3, Date.valueOf("2019-08-15"), 50.0, 10);
		sp3.setSupplier(s2);
		sp3.setItem(i1);
		em.persist(sp3);

		em.getTransaction().commit();

		System.out.println("1. All suppliers name:");
		Query query1 = em.createQuery("select s.sname from Supplier s");
		List<String> supplierNames = query1.getResultList();
		for (String name : supplierNames) {
			System.out.println(name);
		}
		System.out.println();

		System.out.println("2. Suppliers from Delhi:");
		Query query2 = em.createQuery("select s from Supplier s where s.city = 'Delhi'");
		List<Supplier> delhiSuppliers = query2.getResultList();
		for (Supplier s : delhiSuppliers) {
			System.out.println(s);
		}
		System.out.println();

		System.out.println("3. Items supplied by supplier with sid = 1:");
		Query query3 = em.createQuery("select i.name from Supply sp join sp.item i where sp.supplier.sid = 1");
		List<String> itemNames = query3.getResultList();
		for (String itemName : itemNames) {
			System.out.println(itemName);
		}

		em.close();
		emf.close();
	}
}