
package com.example.voiture;

public class Voiture {

    // 1. Attributs privés
    private String marque;
    private String modele;
    private int vitesse;
    private int annee;

    // 2. Constructeur par défaut
    public Voiture() {
        this.marque = "Inconnue";
        this.modele = "Inconnu";
        this.vitesse = 0;
        this.annee = 2020;
    }

    // 3. Constructeur paramétré
    public Voiture(String marque, String modele, int vitesse, int annee) {
        setMarque(marque);
        setModele(modele);
        setVitesse(vitesse);
        setAnnee(annee);
    }

    // 4. Constructeur de copie
    public Voiture(Voiture autre) {
        this.marque = autre.marque;
        this.modele = autre.modele;
        this.vitesse = autre.vitesse;
        this.annee = autre.annee;
    }

    // 5. Getters
    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getVitesse() {
        return vitesse;
    }

    public int getAnnee() {
        return annee;
    }

    // 6. Setters avec validation
    public void setMarque(String marque) {
        if (marque != null && !marque.trim().isEmpty()) {
            this.marque = marque;
        } else {
            System.out.println("Erreur : marque invalide !");
        }
    }

    public void setModele(String modele) {
        if (modele != null && !modele.trim().isEmpty()) {
            this.modele = modele;
        } else {
            System.out.println("Erreur : modele invalide !");
        }
    }

    public void setVitesse(int vitesse) {
        if (vitesse >= 0) {
            this.vitesse = vitesse;
        } else {
            System.out.println("Erreur : vitesse negative !");
        }
    }

    public void setAnnee(int annee) {
        if (annee >= 1886) {
            this.annee = annee;
        } else {
            System.out.println("Erreur : annee invalide !");
        }
    }

    // 7. Methode accelerer
    public void accelerer() {
        vitesse += 10;
        System.out.println("La voiture accelere. Vitesse : " + vitesse + " km/h");
    }

    // 8. Methode freiner
    public void freiner() {
        if (vitesse >= 10) {
            vitesse -= 10;
        } else {
            vitesse = 0;
        }

        System.out.println("La voiture freine. Vitesse : " + vitesse + " km/h");
    }

    // 9. Afficher les informations
    public void afficherInformations() {
        System.out.println("Marque   : " + marque);
        System.out.println("Modele   : " + modele);
        System.out.println("Vitesse  : " + vitesse + " km/h");
        System.out.println("Annee    : " + annee);
    }
}
