import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class Arc_Test {
    @Test 
    public void constructor() {
        Place p1 = new Place("P1", 0);
        Place p2 = new Place("P2", 0);
        Arc a1 = new Arc(p1, p2);

        assertNotNull(a1);
        assertEquals(p1, a1.getFromNode());
        assertEquals(p2, a1.getToNode());
    }
    
    @Test
    public void getToNode() {
        Place p1 = new Place("P1", 0);
        Place p2 = new Place("P2", 0);
        Arc a1 = new Arc(p1, p2);

        assertEquals(p2, a1.getToNode());
    }

    @Test
    public void getFromNode() {
        Place p1 = new Place("P1", 0);
        Place p2 = new Place("P2", 0);
        Arc a1 = new Arc(p1, p2);

        assertEquals(p1, a1.getFromNode());
    }
}
