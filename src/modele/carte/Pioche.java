
package modele.carte;

import java.util.Collection;

public class Pioche extends PaquetBase implements Piochable {

    public Pioche() {
        super();
    }

    public void init(Carte... cartes) {
        vider();
        ajouterCartes(cartes);
        melanger();
    }

    public void init(Collection<Carte> cartes) {
        vider();
        ajouterCartes(cartes);
        melanger();
    }

    @Override
    public Carte prendreCarte() {
        return prendrePremiereCarte();
    }
}
