package modele.carte;

import java.util.stream.Stream;

public interface Paquet extends Iterable<Carte> {
    int getNbCartes();
    Carte voirCarte(int indice);
    Stream<Carte> cartes();
    int getIndice(Carte carte);

    default boolean estVide(){
        //si le paquet ne contient aucune carte
        if(getNbCartes() == 0) {
            return true;
        }
        else return false;
    }

    default Carte voirPremiereCarte(){
        //si il y a au moins une carte, l'indice  existe, donc voirCarte() va nous renvoyer la carte
        if(getNbCartes() != 0) {
            return voirCarte(0);
        }
        return  null;
    }

    default Carte voirDerniereCarte(){
        if(getNbCartes() != 0) {
            return voirCarte(getNbCartes()-1);
        }
        return null;
    }


    }



}
