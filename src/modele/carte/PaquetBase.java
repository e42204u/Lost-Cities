package modele.carte;

import java.util.*;
import java.util.stream.Stream;
import java.util.Iterator;


public abstract class PaquetBase implements Paquet {
    //protected = donne l'accès aux sous-classes (Main, Pioche, PaquetCouleur) <=> diagramme des classes sous formats png sur arche
    protected List<Carte> paquet;

    public PaquetBase() {
        this.paquet = new ArrayList<>();
    }

    protected void ajouterCartes(Carte... cartesAjoutees) {
        for (Carte c : cartesAjoutees) {
            this.paquet.add(c);
        }
    }

    protected void ajouterCartes(Collection<Carte> cartesAjoutees) {
        this.paquet.addAll(cartesAjoutees);
    }

    protected void melanger() {
        Collections.shuffle(paquet);
        //ATTENTION pour mélanger, on utilise shuffle
    }

    protected void vider() {
        this.paquet.clear();
    }

