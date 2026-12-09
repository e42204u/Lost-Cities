package modele.carte;
import java.util.stream.Stream;
public interface Paquet extends Iterable<Carte> {
    int getNbCartes();
    Carte voirCarte(int indice);
    Stream<Carte> cartes();
    int getIndice(Carte carte);

    default boolean estVide() {
        return getNbCartes() == 0;
    }
    default Carte voirPremiereCarte() {
        return estVide() ? null : voirCarte (0);
    }
    default Carte voirDerniereCarte() {
        return estVide() ? null : voirCarte(getNbCartes()-1);
    }
}
