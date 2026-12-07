package org.l3tic.bibliotheque;

public class Revue extends Document {

    private int numero;
    private int annee;

    public Revue(String code, String titre, int numero, int annee) {
        super(code, titre);
        this.numero = numero;
        this.annee = annee;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public void emprunter() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("La revue \"" + getTitre() + "\" a été empruntée.");
        } else {
            System.out.println("La revue \"" + getTitre() + "\" n'est pas disponible.");
        }
    }

    public void rendre() {
        setDisponible(true);
        System.out.println("La revue \"" + getTitre() + "\" a été rendue.");
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Numéro : " + numero);
        System.out.println("Année : " + annee);
    }
}
