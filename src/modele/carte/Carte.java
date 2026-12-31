package modele.carte;

public class Carte implements Comparable<Carte>{ //ici j'ai utilisé comparable et pas compareTo car j'ai besoin de definir l'odre naturel : tri par couleur puis par type
    private final Couleur ;
    private final TypeCarte ;
    public Carte(Couleur couleur, TypeCarte type) {
        this.couleur = couleur;
        this.type = type;
    }
