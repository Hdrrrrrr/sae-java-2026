import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GrapheMatriceTest {

    @Test
    public void testAjouterSommet() {
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterSommet("Chenille");
        assertTrue(g.contient("Chenille"));
    }

    @Test
    public void testSommetInexistant() {
        GrapheMatrice g = new GrapheMatrice(10);
        assertFalse(g.contient("Anneau"));
    }

    @Test
    public void testAjouterArete() {
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterSommet("Chenille");
        g.ajouterSommet("Anneau");
        g.ajouterArete("Chenille", "Anneau", null);
        assertNotNull(g.getArete("Chenille", "Anneau"));
    }

    @Test
    public void testAreteAvecEtiquette() {
        GrapheMatrice g = new GrapheMatrice(10);
        g.ajouterSommet("AppliChenille");
        g.ajouterSommet("Chenille");
        g.ajouterArete("AppliChenille", "Chenille", "create");
        assertEquals("create", g.getArete("AppliChenille", "Chenille"));
    }
}