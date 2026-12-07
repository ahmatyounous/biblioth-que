package org.l3tic.bibliotheque;

public class Livre extends Document {

    private String auteur;
    private int nbPages;

    public Livre(String code, String titre, String auteur, int nbPages) {
        super(code, titre);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getNbPages() {
        return nbPages;
    }

    public void setNbPages(int nbPages) {
        this.nbPages = nbPages;
    }

    public void emprunter() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("Le livre \"" + getTitre() + "\" a été emprunté.");
        } else {
            System.out.println("Le livre \"" + getTitre() + "\" n'est pas disponible.");
        }
    }

    public void rendre() {
        setDisponible(true);
        System.out.println("Le livre \"" + getTitre() + "\" a été rendu.");
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Auteur : " + auteur);
        System.out.println("Nombre de pages : " + nbPages);
    }
}
