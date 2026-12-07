package org.l3tic.bibliotheque;

public class Main {

    public static void main(String[] args) {
        Livre l1 = new Livre("L001", "Java pour les nuls", "Burd", 450);
        Livre l2 = new Livre("L002", "Clean Code", "Robert C. Martin", 464);
        Revue r1 = new Revue("R001", "Science et Vie", 1280, 2024);

        System.out.println("=== Informations initiales ===");
        l1.afficherInfos();
        System.out.println();
        l2.afficherInfos();
        System.out.println();
        r1.afficherInfos();

        System.out.println("\n=== Test d'emprunt ===");
        l1.emprunter();
        l1.emprunter(); // 2e emprunt : doit être refusé

        System.out.println("\n=== Test de retour ===");
        l1.rendre();
        r1.emprunter();
        r1.rendre();

        System.out.println("\n=== État final ===");
        l1.afficherInfos();
        System.out.println();
        r1.afficherInfos();
    }
}
