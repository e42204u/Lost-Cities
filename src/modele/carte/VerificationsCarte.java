package modele.carte;

public class VerificationsCarte {
    private static int nbEchecs = 0;

    private static void verifier(String description, boolean condition) {
        System.out.println((condition ? "[OK]     " : "[ÉCHEC] ") + description);
        if (!condition) {
            nbEchecs++;
        }
    }

    public static void main(String[] args) {
        Carte c1 = new Carte(Couleur.JAUNE, TypeCarte.DEUX);
        Carte c2 = new Carte(Couleur.JAUNE, TypeCarte.TROIS);
        Carte c3 = new Carte(Couleur.BLANC, TypeCarte.PARI);

        verifier("JAUNE-DEUX < JAUNE-TROIS", c1.compareTo(c2) < 0);
        verifier("JAUNE-TROIS < BLANC-PARI", c2.compareTo(c3) < 0);
        verifier("une carte est égale à elle-même", c1.compareTo(c1) == 0);

        Main main = new Main();
        verifier("une main neuve est vide", main.estVide());
        main.ajouterCartes(c3, c1, c2);
        verifier("la main contient 3 cartes", main.getNbCartes() == 3);
        verifier("la main est triée", main.voirPremiereCarte() == c1);

        System.out.println(nbEchecs == 0
                ? "Toutes les vérifications passent."
                : nbEchecs + " vérification(s) en échec.");
    }
}
