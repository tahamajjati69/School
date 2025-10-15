package com.example.tp;

public class Livre {
    private static int compteur = 0;
    private final int id;
    private String titre;
    private Auteur auteur;

    public Livre(String titre, Auteur auteur) {
        this.id = ++compteur;
        this.titre = titre;
        this.auteur = auteur;
        if (this.auteur != null) {
            this.auteur.ajouterLivre(this); 
        }
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public Auteur getAuteur() { return auteur; }
    public void setAuteur(Auteur auteur) {
        this.auteur = auteur;
        if (auteur != null && !auteur.getLivres().contains(this)) {
            auteur.ajouterLivre(this);
        }
    }

    @Override
    public String toString() {
        return "Livre[id=" + id +
               ", titre=" + titre +
               ", auteur=" + (auteur != null ? auteur.getNom() : "Aucun") +
               "]";
    }
}
