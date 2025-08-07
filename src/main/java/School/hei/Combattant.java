package School.hei;

import java.util.List;

public class Combattant {
    private String id;
    private String nom;
    private String prenom;
    private String NomDeCombattant;
    private Float poids;
    private List<String> Titre;

    public Combattant(String id, String nom, String prenom, String nomDeCombattant, Float poids, List<String> titre) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        NomDeCombattant = nomDeCombattant;
        this.poids = poids;
        Titre = titre;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNomDeCombattant() {
        return NomDeCombattant;
    }

    public Float getPoids() {
        return poids;
    }

    public List<String> getTitre() {
        return Titre;
    }
}
