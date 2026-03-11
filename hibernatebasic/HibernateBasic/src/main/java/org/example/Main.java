package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.model.Trainer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf =  Persistence.createEntityManagerFactory("trainingcapg_pu");
        EntityManager em = emf.createEntityManager();
        System.out.println(em);

        em.getTransaction().begin();
        Trainer trainer1 = new Trainer();
        trainer1.setName("Pawan");
        trainer1.setSpecialization("JAVA");

        Trainer trainer2 = new Trainer();
        trainer2.setName("Rahul");
        trainer2.setSpecialization("C++");
        em.persist(trainer2);

        Trainer trainer = em.find(Trainer.class, 2);
        System.out.println(trainer);

        em.getTransaction().commit();

        em.close();
        emf.close();
    }
}
