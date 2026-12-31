package modele.carte;

public class Carte implements Comparable<Carte>{ //ici j'ai utilisé comparable et pas compareTo car j'ai besoin de definir l'odre naturel : tri par couleur puis par type
    private final Couleur couleur;
    private final TypeCarte type ;
    public Carte(Couleur couleur, TypeCarte type) {
        this.couleur = couleur;
        this.type = type;
    }
    public Couleur getCouleur() {
        return couleur;
    }

    public TypeCarte getType() {
        return type;
    }

    @Override
    public int compareTo(Carte o) {
        //les enums de java sont deja comparable par leur ordre de déclaration :
        int difference = this.couleur.compareTo(o.couleur);
        // si les deux cartes qu'on compare ont la meme couleur, on départage par type (pari, deux ...dix) :
        if (difference == 0) {
            difference = this.type.compareTo(o.type);
        }
        return difference;
    }

    public String toString(){
        if(getType().getValeur() == 0){
            return couleur + " P";
        }
        return couleur + " " + getType().getValeur();
    }

}

