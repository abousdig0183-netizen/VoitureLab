
package com.example.voiture;

public class Main {

    public static void main(String[] args) {

        // 1. Objet avec constructeur par defaut
        System.out.println("=== Constructeur par defaut ===");

        Voiture voiture1 = new Voiture();
        voiture1.afficherInformations();

        // 2. Objet avec constructeur parametre
        System.out.println("\n=== Constructeur parametre ===");

        Voiture voiture2 = new Voiture("Toyota", "Corolla", 80, 2022);
        voiture2.afficherInformations();

        // 3. Objet avec constructeur de copie
        System.out.println("\n=== Constructeur de copie ===");

        Voiture voiture3 = new Voiture(voiture2);
        voiture3.afficherInformations();

        // 4. Tester accelerer
        System.out.println("\n=== Acceleration ===");

        voiture2.accelerer();
        voiture2.accelerer();

        // 5. Tester freiner
        System.out.println("\n=== Freinage ===");

        voiture2.freiner();

        // 6. Tester les setters
        System.out.println("\n=== Modification des attributs ===");

        voiture2.setMarque("BMW");
        voiture2.setModele("Serie 3");
        voiture2.setVitesse(120);
        voiture2.setAnnee(2024);

        voiture2.afficherInformations();

        // 7. Tester les cas invalides
        System.out.println("\n=== Tests des valeurs invalides ===");

        voiture2.setMarque("");
        voiture2.setModele(null);
        voiture2.setVitesse(-50);
        voiture2.setAnnee(1800);

        // Afficher les valeurs apres les erreurs
        System.out.println("\n=== Etat final ===");
        voiture2.afficherInformations();
    }
}
