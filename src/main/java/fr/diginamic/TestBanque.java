package fr.diginamic;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TestBanque {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("pu_banque");
        EntityManager em = emf.createEntityManager();

        EntityTransaction transaction = em.getTransaction();
        transaction.begin();

        // --- Banque ---
        Banque banque = new Banque("Crédit Occitan");
        em.persist(banque);

        // --- Client 1, avec un compte associé à 2 clients ---
        Client client1 = new Client("Brigand", "Pierre", LocalDate.of(1985, 3, 12));
        client1.setAdresse(new Adresse(12, "Rue des Lilas", 34000, "Montpellier"));
        em.persist(client1);

        Client client2 = new Client("YU", "Cheng", LocalDate.of(1990, 7, 21));
        client2.setAdresse(new Adresse(5, "Avenue de la Mer", 34200, "Sète"));
        em.persist(client2);

        Compte compteCommun = new Compte("FR-COM-001", 1500.0);
        compteCommun.setBanque(banque);
        em.persist(compteCommun);

        // Association ManyToMany : compte commun aux 2 clients
        client1.getComptes().add(compteCommun);
        client2.getComptes().add(compteCommun);
        compteCommun.getClients().add(client1);
        compteCommun.getClients().add(client2);

        // --- Client 3, avec plusieurs comptes (1 AssuranceVie + 1 LivretA) ---
        Client client3 = new Client("BERRAD", "Hicham", LocalDate.of(1978, 11, 5));
        client3.setAdresse(new Adresse(8, "Rue du Port", 34500, "Béziers"));
        em.persist(client3);

        AssuranceVie assuranceVie = new AssuranceVie("FR-AV-002", 5000.0, LocalDate.of(2035, 12, 31), 2.5);
        assuranceVie.setBanque(banque);
        em.persist(assuranceVie);

        LivretA livretA = new LivretA("FR-LA-003", 2000.0, 3.0);
        livretA.setBanque(banque);
        em.persist(livretA);

        client3.getComptes().add(assuranceVie);
        client3.getComptes().add(livretA);
        assuranceVie.getClients().add(client3);
        livretA.getClients().add(client3);

        // --- Opérations sur le compte commun ---
        Virement virement = new Virement(LocalDateTime.now(), 250.0, "Virement loyer", "IBAN FR76 XXXX");
        virement.setCompte(compteCommun);
        em.persist(virement);

        Operation operation = new Operation(LocalDateTime.now(), 89.90, "Achat en ligne");
        operation.setCompte(compteCommun);
        em.persist(operation);

        transaction.commit();

        System.out.println("Données insérées avec succès !");
        System.out.println(banque);
        System.out.println(client1);
        System.out.println(client2);
        System.out.println(client3);
        System.out.println(compteCommun);
        System.out.println(assuranceVie);
        System.out.println(livretA);
        System.out.println(virement);
        System.out.println(operation);

        em.close();
        emf.close();
    }
}