import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class InterlockingImpl_Test {
    @Test
    public void addTrain_train329() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
    }

    @Test (expected = IllegalArgumentException.class)
    public void addTrain_train329_nameInUse() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        program.addTrain("Train329", 1, 9);
    }

    @Test (expected = IllegalStateException.class)
    public void addTrain_train329_sectionOccupied() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        program.addTrain("Train330", 1, 9);
    }

    
    @Test (expected = IllegalStateException.class)
    public void addTrain_train329_train330_success() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        program.addTrain("Train330", 1, 9);
    }

    @Test 
    public void getSection_returnsTrainOccupying() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        String trainName = program.getSection(1);
        assertEquals("Train329", trainName);
    }

    @Test 
    public void getTrain_correctTrack() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        int section = program.getTrain("Train329");
        assertEquals(1, section);

    }
}
