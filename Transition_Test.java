import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;

import org.junit.Test;

public class Transition_Test {
    @Test
    public void constructor() {
        HashMap<Place, Integer> inputArcs = new HashMap<Place, Integer>();
        HashMap<Place, Integer> outputArcs = new HashMap<Place, Integer>();
        inputArcs.put(new Place("P3_S", 0), 1);
        outputArcs.put(new Place("P7_S", 0), 1);
        Transition T_3to7_S = new Transition("T_3to7_S", inputArcs, outputArcs);
        assertNotNull(T_3to7_S);
        assertEquals("T_3to7_S", T_3to7_S.name);
    }

    @Test
    public void isEnabled_False() {
        HashMap<Place, Integer> inputArcs = new HashMap<Place, Integer>();
        HashMap<Place, Integer> outputArcs = new HashMap<Place, Integer>();
        inputArcs.put(new Place("P3_S", 0), 1);
        outputArcs.put(new Place("P7_S", 0), 1);
        Transition T_3to7_S = new Transition("T_3to7_S", inputArcs, outputArcs);

        assertFalse(T_3to7_S.isEnabled());
    }

    @Test
    public void isEnabled_True() {
        HashMap<Place, Integer> inputArcs = new HashMap<Place, Integer>();
        HashMap<Place, Integer> outputArcs = new HashMap<Place, Integer>();
        inputArcs.put(new Place("P3_S", 1), 1);
        outputArcs.put(new Place("P7_S",1), 1);
        Transition T_3to7_S = new Transition("T_3to7_S", inputArcs, outputArcs);

        assertTrue(T_3to7_S.isEnabled());
    }

    @Test
    public void isEnabled_FalseWithInsufficientTokensTwoPlaces() {
        HashMap<Place, Integer> inputArcs = new HashMap<Place, Integer>();
        HashMap<Place, Integer> outputArcs = new HashMap<Place, Integer>();
        inputArcs.put(new Place("P3_S", 1), 1);
        inputArcs.put(new Place("P3_S", 0), 1);
        outputArcs.put(new Place("P7_S", 0), 1);
        Transition T_3to7_S = new Transition("T_3to7_S", inputArcs, outputArcs);

        assertFalse(T_3to7_S.isEnabled());
    }

    @Test 
    public void fire_success() {
        HashMap<Place, Integer> inputArcs = new HashMap<Place, Integer>();
        HashMap<Place, Integer> outputArcs = new HashMap<Place, Integer>();
        Place P3 = new Place("P3_S", 1);
        inputArcs.put(P3, 1);
        Place P7 = new Place( "P7_S", 0);
        outputArcs.put(P7, 1);
        Transition T_3to7_S = new Transition("T_3to7_S", inputArcs, outputArcs);

        T_3to7_S.fire();

        assertFalse(T_3to7_S.isEnabled());
        assertEquals(1, P7.tokenCount);
    }


    @Test 
    public void fire_fail() {
        HashMap<Place, Integer> inputArcs = new HashMap<Place, Integer>();
        HashMap<Place, Integer> outputArcs = new HashMap<Place, Integer>();
        Place P3 = new Place("P3_S", 0);
        inputArcs.put(P3, 1);
        Place P7 = new Place( "P7_S", 0);
        outputArcs.put(P7, 1);
        Transition T_3to7_S = new Transition("T_3to7_S", inputArcs, outputArcs);

        T_3to7_S.fire();

        assertFalse(T_3to7_S.isEnabled());
        assertEquals(0, P7.tokenCount);
    }
}