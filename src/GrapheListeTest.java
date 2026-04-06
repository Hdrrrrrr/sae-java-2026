import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GrapheListeTest {

    @Test
    public void testAjouterSommet() {
        GrapheListe g = new GrapheListe();
        g.ajouterSommet("Chenille");
        assertTrue(g.contient("Chenille"));
    }

    @Test
    public void testSommetInexistant() {
        GrapheListe g = new GrapheListe();
        assertFalse(g.contient("Anneau"));
    }

    @Test
    public void testAjouterArete() {
        GrapheListe g = new GrapheListe();
        g.ajouterSommet("Chenille");
        g.ajouterSommet("Anneau");
        g.ajouterArete("Chenille", "Anneau", null);
        assertEquals("Anneau", g.getVoisins("Chenille").get(0)[0]);
    }

    @Test
    public void testAreteAvecEtiquette() {
        GrapheListe g = new GrapheListe();
        g.ajouterSommet("AppliChenille");
        g.ajouterSommet("Chenille");
        g.ajouterArete("AppliChenille", "Chenille", "create");
        assertEquals("create", g.getVoisins("AppliChenille").get(0)[1]);
    }
}
