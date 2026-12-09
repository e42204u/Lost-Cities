package modele.carte;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
public abstract class PaquetBase implements Paquet {
    protected final List<Carte> cartes = new ArrayList<>();
    protected void ajouterCarte(Carte... nouvellesCartes) {
        if (nouvellesCartes == null) {
            return;
        }
        Collections.addAll(cartes, nouvellesCartes);
        }

        protected void ajouterCarte(Collection<Carte> nouvellesCartes) {
        if (nouvellesCartes != null) {

            cartes.addAll(nouvellesCartes);
        }

        protected void melanger (){
            Collections.shuffle(cartes);
        }
        protected void vider (){
            cartes.clear();
        }
        protected Carte prendreCarte (int indice){
            if (indice < 0 || indice >= cartes.size()){
                return null;
            }
            return cartes.remove(indice);
        }
        protected Carte prendrePremiereCarte() {
            return estVide () ? null : prendreCarte(0);
            }
        protected Carte prendreDerniereCarte() {
            return estVide () ? null : prendreCarte (cartes.size() -1);
            }
        protected void trier(){
            Collections.sort(cartes);
            }
        @Override
            public int getNbCartes() {
            return cartes.size();
            }
        @Override
            public Carte voirCarte(int indice){
            if (indice < 0 || indice >= cartes.size()){
                return null;
            }
            return cartes.get(indice);
            }
        @Override
            public Stream<Carte> cartes () {
            return cartes.stream();
            }
        @Override
            public int getIndice(Carte carte){
            return cartes.indexOf(carte);
            }
        @Override
            public Iterator<Carte> iterator() {
            return Collections.unmodifiableList(cartes).iterator();
            }
        @Override
            public String toString() {
            return estVide() ? "(Vide)": cartes.toString();
            }
            }
}

