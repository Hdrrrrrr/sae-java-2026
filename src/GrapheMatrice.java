import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GrapheMatrice {

    private List<String> sommets;
    private String[][] matrice;
    private int taille;

    public GrapheMatrice(int tailleMax) {
        this.sommets = new ArrayList<>();
        this.matrice = new String[tailleMax][tailleMax];
        this.taille = tailleMax;
    }

    public void ajouterSommet(String sommet) {
        if (!sommets.contains(sommet)) {
            sommets.add(sommet);
        }
    }

    public void ajouterArete(String depart, String arrivee, String etiquette) {
        int i = sommets.indexOf(depart);
        int j = sommets.indexOf(arrivee);
        if (i != -1 && j != -1) {
            matrice[i][j] = etiquette != null ? etiquette : "oui";
        }
    }

    public boolean contient(String sommet) {
        return sommets.contains(sommet);
    }

    public List<String> getSommets() {
        return new ArrayList<>(sommets);
    }

    public String getArete(String depart, String arrivee) {
        int i = sommets.indexOf(depart);
        int j = sommets.indexOf(arrivee);
        if (i != -1 && j != -1) return matrice[i][j];
        return null;
    }
}