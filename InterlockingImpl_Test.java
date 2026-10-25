import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class InterlockingImpl_Test {
    @Test
    public void addTrain_train329() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
    }

    @Test(expected = IllegalArgumentException.class)
    public void addTrain_train329_nameInUse() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        program.addTrain("Train329", 1, 9);
    }

    @Test(expected = IllegalStateException.class)
    public void addTrain_train329_sectionOccupied() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        program.addTrain("Train330", 1, 9);
    }

    @Test(expected = IllegalStateException.class)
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

    @Test
    public void findRoute_valid() {
        int[] route = InterlockingImpl.findRoute(1, 9);
        int[] expected = new int[] { 1, 5, 9 };
        assertEquals(expected[0], route[0]);
        assertEquals(expected[1], route[1]);
        assertEquals(expected[2], route[2]);
        assertEquals(expected.length, route.length);
    }

    @Test
    public void findRoute_invalidIsNull() {
        int[] route = InterlockingImpl.findRoute(1, 3);
        assertEquals(null, route);
    }

    @Test
    public void moveTrains_success_1() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);

        String[] trains = new String[] { "Train329" };
        int trainsMoved = program.moveTrains(trains);

        assertEquals(1, trainsMoved);
    }

    @Test(expected = IllegalArgumentException.class)
    public void moveTrains_failed_alreadyExitedCorridor() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);

        String[] trains = new String[] { "Train329" };
        program.moveTrains(trains);
        program.moveTrains(trains);
        program.moveTrains(trains);
        program.moveTrains(trains);
        program.moveTrains(trains);
    }

    @Test(expected = IllegalArgumentException.class)
    public void moveTrains_failed_doesNotExist() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        program.addTrain("Train341", 3, 4);

        String[] trains = new String[] { "TrainPooPoo", "Train341" };
        program.moveTrains(trains);
    }

    @Test
    public void moveTrains_success_2() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train329", 1, 9);
        program.addTrain("Train341", 3, 4);

        String[] trains = new String[] { "Train329", "Train341" };
        int trainsMoved = program.moveTrains(trains);
        int section = program.getTrain("Train341");

        // assertEquals(2, trainsMoved);
        assertEquals(4, section);
    }

    @Test
    public void moveTrains_moveTrain324_addTrain129_between() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train324", 3, 4);

        program.moveTrains(new String[] { "Train324" });
        program.addTrain("Train129", 1, 9);
        program.moveTrains(new String[] { "Train324", "Train129" });
    }

    @Test
    public void testcase010() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train486", 9, 2);
        program.moveTrains(new String[] { "Train486" });
        program.addTrain("Train487", 9, 2);
        program.addTrain("Train488", 10, 2);
        program.moveTrains(new String[] { "Train486", "Train487", "Train488" });
    }

    @Test
    public void testcase005() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train465", 4, 3);
        program.addTrain("Train466", 1, 9);
        program.addTrain("Train467", 10, 2);
        program.moveTrains(new String[] { "Train467" });
        program.addTrain("Train468", 3, 11);
        program.addTrain("Train469", 11, 3);
        program.moveTrains(new String[] { "Train465", "Train466", "Train467", "Train468", "Train469" });
    }

    @Test
    public void moveTrainToSection03TransitionOk25() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train314", 4, 3);
        program.moveTrains(new String[] { "Train314" });
        program.addTrain("Train315", 4, 3);
        program.moveTrains(new String[] { "Train314", "Train315" });
    }

    @Test
    public void moveTrainToSection03TransitionOk20() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train300", 3, 4);
        program.moveTrains(new String[] { "Train300" });
        program.addTrain("Train301", 11, 3);
        program.moveTrains(new String[] { "Train301" });
        program.moveTrains(new String[] { "Train301" });
        program.addTrain("Train302", 11, 3);
        program.moveTrains(new String[] { "Train302" });

        int moved = program.moveTrains(new String[] { "Train300", "Train301", "Train302" });
        
        assertEquals(3, moved);
        assertEquals(-1, program.getTrain("Train300"));
        assertEquals(-1, program.getTrain("Train301"));
        assertEquals(3, program.getTrain("Train302"));
        assertEquals("Train302", program.getSection(3));
        assertNull(program.getSection(11));
    }

    @Test 
    public void moveTrainToSection03TransitionOk55() {
        InterlockingImpl program = new InterlockingImpl();
        program.addTrain("Train420", 4, 3);
        program.addTrain("Train421", 1, 9);
        program.addTrain("Train422", 10, 2);
        program.moveTrains(new String[]{"Train422"});
        program.addTrain("Train423", 11, 3);
        program.moveTrains(new String[]{"Train423"});
        program.addTrain("Train424", 11, 3);
        int moved = program.moveTrains(new String[] { "Train420", "Train421", "Train422", "Train423", "Train424" });
        assertEquals(2, moved);
        assertEquals(4, program.getTrain("Train420"));
        assertEquals(5, program.getTrain("Train421"));
        assertEquals(2, program.getTrain("Train422"));
        assertEquals(3, program.getTrain("Train423"));
        assertEquals(11, program.getTrain("Train424"));
    }
}
