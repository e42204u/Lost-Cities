package modele.carte;

public enum TypeCarte {
    PARI(0),
    DEUX(2),
    TROIS(3),
    QUATRE(4),
    CINQ(5),
    SIX(6),
    SEPT(7),
    HUIT(8),
    NEUF(9),
    DIX(10);

    private final int valeur;

    TypeCarte(int valeur) {
        this.valeur = valeur; /*en java, le constructeur d'un enum est
        toujours privé ducoup on ne peut pas faire new TypeCarte() */
    }

    public int getValeur() {
        return valeur;
    }
}
