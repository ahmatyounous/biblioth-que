package org.l3tic.bibliotheque;

public class Document {

    private String code;
    private String titre;
    private boolean disponible = true;

    public Document(String code, String titre) {
        setCode(code);
        setTitre(titre);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code ne doit pas être vide.");
        }
        this.code = code;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        if (titre == null || titre.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre ne doit pas être vide.");
        }
        this.titre = titre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void afficherInfos() {
        System.out.println("Code : " + code);
        System.out.println("Titre : " + titre);
        System.out.println("État : " + (disponible ? "Disponible" : "Emprunté"));
    }
}
