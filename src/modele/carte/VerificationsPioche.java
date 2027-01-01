
package modele.carte;

public class VerificationsPioche {

    private static void verifier(String description, boolean condition) {
        System.out.println((condition ? "[OK] " : "[ÉCHEC] ") + description);
    }

    public static void main(String[] args) {

        Pioche pioche = new Pioche();

        Carte c1 = new Carte(Couleur.ROUGE, TypeCarte.DEUX);
        Carte c2 = new Carte(Couleur.BLEU, TypeCarte.CINQ);
        Carte c3 = new Carte(Couleur.VERT, TypeCarte.PARI);

        verifier("La pioche neuve est vide", pioche.estVide());

        pioche.init(c1, c2, c3);

        verifier("La pioche contient 3 cartes", pioche.getNbCartes() == 3);

        Carte premiere = pioche.voirPremiereCarte();

        verifier("On retire la premiere carte", pioche.prendreCarte() == premiere);

        verifier("Il reste 2 cartes", pioche.getNbCartes() == 2);

        pioche.prendreCarte();
        pioche.prendreCarte();

        verifier("La pioche est vide", pioche.estVide());

        verifier("Piocher dans une pioche vide retourne null",
                pioche.prendreCarte() == null);
    }
}
