import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class Transition_Test {
    @Test
    public void constructor() {
        Transition T_3to7_S = new Transition("T_3to7_S");

        assertNotNull(T_3to7_S);
        assertEquals("T_3to7_S", T_3to7_S.name);
    }

    @Test
    public void isEnabled_False() {
        Place P3_S = new Place("P3_S", 0);
        Place P7_S = new Place("P7_S", 0);
        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(P3_S);
        T_3to7_S.addOutputArc(P7_S);

        assertFalse(T_3to7_S.isEnabled());
    }

    @Test
    public void isEnabledIgnoring_True() {
        Place P3_S = new Place("P3_S", 1);
        Place P7_S = new Place("P4_S", 0);
        Place FCross = new Place("FCross", 1);
        Place F7 = new Place("F7", 1);
        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(P3_S);
        T_3to7_S.addInputArc(F7);
        T_3to7_S.addInputArc(FCross);
        T_3to7_S.addOutputArc(P7_S);

        // Both free places have tokens
        assertTrue(T_3to7_S.isEnabledIgnoring("F7"));
    }

    @Test
    public void isEnabled_FalseWithInsufficientTokensTwoPlaces() {
        Place P3_S = new Place("P3_S", 0);
        Place P7_S = new Place("P7_S", 0);
        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(P3_S, 2);
        T_3to7_S.addOutputArc(P7_S);
        P3_S.addTokens(1);

        assertFalse(T_3to7_S.isEnabled());
    }

    @Test
    public void isEnabledIgnoring_False() {
        Place P3_S = new Place("P3_S", 1);
        Place P7_S = new Place("P4_S", 0);
        Place FCross = new Place("FCross", 0);
        Place F7 = new Place("F7", 1);
        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(P3_S);
        T_3to7_S.addInputArc(F7);
        T_3to7_S.addInputArc(FCross);
        T_3to7_S.addOutputArc(P7_S);
        // F7 has a token indicating section 7 free
        // FCross has no token
        // Ignoring only F7, it should not be enabled since FCross lacking
        assertFalse(T_3to7_S.isEnabledIgnoring("F7"));
    }

    @Test
    public void isEnabled_True() {
        Place P3_S = new Place("P3_S", 0);
        Place P7_S = new Place("P7_S", 0);
        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(P3_S);
        T_3to7_S.addOutputArc(P7_S);

        P3_S.addTokens(1);

        assertTrue(T_3to7_S.isEnabled());
    }

    @Test
    public void fire_success() {
        Place P3_S = new Place("P3_S", 0);
        Place P7_S = new Place("P7_S", 0);
        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(P3_S);
        T_3to7_S.addOutputArc(P7_S);
        P3_S.addTokens(1);
        T_3to7_S.fire();

        assertFalse(T_3to7_S.isEnabled());
        assertEquals(1, P7_S.tokenCount);
    }

    @Test
    public void fire_fail() {
        Place P3_S = new Place("P3_S", 0);
        Place P7_S = new Place("P7_S", 0);
        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(P3_S);
        T_3to7_S.addOutputArc(P7_S);

        T_3to7_S.fire();

        assertFalse(T_3to7_S.isEnabled());
        assertEquals(0, P7_S.tokenCount);
    }
}