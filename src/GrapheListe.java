import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GrapheListe {

    private HashMap<String, List<String[]>> adjacence;

    public GrapheListe() {
        this.adjacence = new HashMap<>();
    }

    public void ajouterSommet(String sommet) {
        if (!adjacence.containsKey(sommet)) {
            adjacence.put(sommet, new ArrayList<>());
        }
    }

    public void ajouterArete(String depart, String arrivee, String etiquette) {
        if (adjacence.containsKey(depart) && adjacence.containsKey(arrivee)) {
            adjacence.get(depart).add(new String[]{arrivee, etiquette});
        }
    }

    public List<String[]> getVoisins(String sommet) {
        return adjacence.getOrDefault(sommet, new ArrayList<>());
    }

    public boolean contient(String sommet) {
        return adjacence.containsKey(sommet);
    }

    public List<String> getSommets() {
        return new ArrayList<>(adjacence.keySet());
    }
}