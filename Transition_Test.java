import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;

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