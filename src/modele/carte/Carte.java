package modele.carte;

import java.util.Comparator;
import java.util.Objects;

public class Carte implements Comparable<Carte> {
    private static final Comparator<Carte> ORDRE =
            Comparator.comparing(Carte::getCouleur).thenComparing(Carte::getType);

    private final Couleur couleur;
    private final TypeCarte type;

    public Carte(Couleur couleur, TypeCarte type) {
        this.couleur = Objects.requireNonNull(couleur);$
        this.type = Objects.requireNonNull(type);
    }
    public Couleur getCouleur() {return couleur; }
    public TypeCarte getType() {retrun type; }
}
