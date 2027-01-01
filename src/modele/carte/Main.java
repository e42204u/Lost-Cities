package modele.carte;

import java.util.Collection;

public class Main extends PaquetBase{
    public Main(){
        super();
    }
    public void ajouterCartes(Carte... carte){
        super.ajouterCartes(carte);
        super.trier();
    }
    public void ajouterCartes(Collection<Carte> cartes){
        super.ajouterCartes(cartes);
        super.trier();
    }
    public Carte prendreCarte(int indice){
        return super.prendreCarte(indice);
    }
}