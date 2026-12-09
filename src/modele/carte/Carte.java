package modele.carte;

import java.util.Comparator;
import java.util.Objects;

public class Carte implements Comparable<Carte> {
    private static final Comparator<Carte> ORDRE =
            Comparator.comparing(Carte::getCouleur).thenComparing(Carte::getType);

    private final Couleur couleur;
    private final TypeCarte type;

    public Carte(Couleur couleur, TypeCarte type) {
        this.couleur = Objects.requireNonNull(couleur);
        this.type = Objects.requireNonNull(type);
    }
    public Couleur getCouleur() {return couleur; }
    public TypeCarte getType() {return type; }

    @Override
    public int comapreTo(Carte o) { //o=autre carte
        if (o==null){
            retrun 1;
        }
        return ORDRE.compare(this, o);
    }
    @Override
    public String toString(){
        int val = type.getValeur();
        return couleur + (val == 0 ? "P" : " " +val);
    }
    @Override
    public boolean equals(Object o){
        return o instanceof Carte c && couleur == c.couleur && type == c.type;
    }
    @Override
    public int hashCode(){
        return Objects.hash(couleur,type);
    }

    @Override
    public int compareTo(Carte o) {
        return 0;
    }
}
