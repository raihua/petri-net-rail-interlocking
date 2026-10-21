import static org.junit.Assert.assertEquals; // Static import for clean assertions
import org.junit.Before;
import org.junit.Test;

public class PlaceTest {
    @Test
    public void contructor() {
        Place p1 = new Place("1", 2);

        assertEquals(2, p1.tokenCount);
        assertEquals("1", p1.name);
    }

    @Test
    public void addTokens_1() {
        Place p1 = new Place("1", 2);
        p1.addTokens(1);
        assertEquals(3, p1.tokenCount);
    }

    @Test (expected = IllegalArgumentException.class)
    public void addTokens_negativeTokenArgument() {
        Place p1 = new Place("1", 2);
        p1.addTokens(-1);
    }

    @Test (expected = IllegalArgumentException.class)
    public void removeTokens_1() {
        Place p1 = new Place("1", 2);
        p1.removeTokens(1);
        assertEquals(1, p1.tokenCount);
    }

    @Test (expected = IllegalArgumentException.class)
    public void removeTokens_throwsIllegalArgumentException() {
        Place p1 = new Place("1", 2);
        p1.removeTokens(3);
    }

    @Test (expected = IllegalArgumentException.class)
    public void removeTokens_negativeTokenArgument() {
        Place p1 = new Place("1", 2);
        p1.removeTokens(-3);
    }
}