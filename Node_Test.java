import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class Node_Test {
    @Test 
    public void contructor() {
        Node n = new Node("Train1");
        assertNotNull(n);
        assertEquals("Train1", n.name);
    }

    @Test 
    public void getName_Train1() {
        Node n = new Node("Train1");
        assertEquals("Train1", n.getName());
    }
}
