import org.example.OportunidadeEstudo;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class OportunidadeEstudoTest {
    private OportunidadeEstudo svc;

    @Before
    public void setup() {
        svc = new OportunidadeEstudo();
    }

    @Test
    public void testCenario1() {
        double r = svc.calcularBolsa(1500, 9.5, "graduacao");
        assertEquals(90.0, r, 0.0001);
    }

    @Test
    public void testCenario2() {
        double r = svc.calcularBolsa(3500, 8.5, "pos");
        assertEquals(50.0, r, 0.0001);
    }

    @Test
    public void testCenario3() {
        double r = svc.calcularBolsa(4500, 7.0, "tecnico");
        assertEquals(35.0, r, 0.0001);
    }

    @Test
    public void testCenario4() {
        double r = svc.calcularBolsa(5000, 5.0, "graduacao");
        assertEquals(0.0, r, 0.0001);
    }

    @Test
    public void testCenario5() {
        double r = svc.calcularBolsa(1000, 10.0, "tecnico");
        assertEquals(100.0, r, 0.0001); // limite deve ser 100, não 95
    }

    @Test
    public void testCenario6() {
        double r = svc.calcularBolsa(4000, 6.0, "pos");
        assertEquals(0.0, r, 0.0001);
    }
}
