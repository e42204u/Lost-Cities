package modele.carte;

import java.util.Collection; //permet d'accepter les collections comme List, Set... lors de l'ajout

public class Main extends PaquetBase{
    public Main(){
        super();//
    }
    //rend l'ajout public
    public void ajouterCartes(Carte... carte){
        super.ajouterCartes(carte);
        super.trier();
    }
    //ajout de plusieurs cartes d'un coup
    public void ajouterCartes(Collection<Carte> cartes){
        super.ajouterCartes(cartes);
        super.trier();
    }
    //expose en public le retrait à un indice precis
    public Carte prendreCarte(int indice){
        return super.prendreCarte(indice);
    }
}