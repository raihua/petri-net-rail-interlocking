import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Interlocking Implementation of assignment Interlocking interface.
 */
public class InterlockingImpl implements Interlocking {
    HashMap<String, Transition> transitions;
    HashMap<String, Train> trains;

    // Entry sections, grouped by the direction trains travel after entering.
    static final Set<Integer> SOUTH_ENTRY_SECTIONS = Set.of(1, 3);
    static final Set<Integer> NORTH_ENTRY_SECTIONS = Set.of(4, 9, 10, 11);

    static final int[][] ROUTES = {
            // South Routes
            { 1, 5, 9 },
            { 1, 5, 8 },
            { 3, 4 },
            { 3, 7, 11 },
            // North Routes
            { 4, 3 },
            { 9, 6, 2 },
            { 10, 6, 2 },
            { 11, 7, 3 },
    };

    InterlockingImpl() {
        this.trains = new HashMap<>();
        this.transitions = new HashMap<>();
        buildPetriNet();
    }

    /***
     * {@return the route with matching beginning and exit section}
     * 
     * @param entryTrackSection       Integer representing the entry section
     * @param destinationTrackSection Integer representing the exit section
     */
    static int[] findRoute(int entryTrackSection, int destinationTrackSection) {
        for (int[] route : ROUTES) {
            if (route[0] == entryTrackSection && route[route.length - 1] == destinationTrackSection) {
                return route;
            }
        }
        return null;
    }

    /** Petri net builder */
    public void buildPetriNet() {
        /**
         * Naming conventions
         * P - place
         * x - an integer representing a section
         * F - free place
         * S - south direction
         * N - north direction
         */
        Place P1_S = new Place("P1_S", 0);
        Place F1 = new Place("F1", 1);
        Place P2_N = new Place("P2_N", 0);
        Place F2 = new Place("F2", 1);
        Place P3_S = new Place("P3_S", 0);
        Place P3_N = new Place("P3_N", 0);
        Place F3 = new Place("F3", 1);
        Place P4_S = new Place("P4_S", 0);
        Place P4_N = new Place("P4_N", 0);
        Place F4 = new Place("F4", 1);
        Place P5_S = new Place("P5_S", 0);
        Place P5_N = new Place("P5_N", 0);
        Place F5 = new Place("F5", 1);
        Place P6_N = new Place("P6_N", 0);
        Place F6 = new Place("F6", 1);
        Place P7_S = new Place("P7_S", 0);
        Place P7_N = new Place("P7_N", 0);
        Place F7 = new Place("F7", 1);
        Place P8_S = new Place("P8_S", 0);
        Place F8 = new Place("F8", 1);
        Place P9_S = new Place("P9_S", 0);
        Place P9_N = new Place("P9_N", 0);
        Place F9 = new Place("F9", 1);
        Place P10_N = new Place("P10_N", 0);
        Place F10 = new Place("F10", 1);
        Place P11_S = new Place("P11_S", 0);
        Place P11_N = new Place("P11_N", 0);
        Place F11 = new Place("F11", 1);
        Place F1F6 = new Place("F1_F6", 2);

        /***
         * Naming conventions
         * T - transition
         * in - entry
         * x - an integer representing a section
         * to - joining from x to y
         * y - an integer reperesenting a section
         * S - south direction
         * N - north direction
         * out - exit
         */
        Transition T_in1_S = new Transition("T_in1_S");
        T_in1_S.addInputArc(F1F6, 1);
        T_in1_S.addInputArc(F1, 1);
        T_in1_S.addOutputArc(P1_S, 1);
        this.transitions.put(T_in1_S.name, T_in1_S);

        Transition T_1to5_S = new Transition("T_1to5_S");
        T_1to5_S.addInputArc(P1_S, 1);
        T_1to5_S.addInputArc(F5, 1);
        T_1to5_S.addOutputArc(P5_S, 1);
        T_1to5_S.addOutputArc(F1, 1);
        T_1to5_S.addOutputArc(F1F6, 1);
        this.transitions.put(T_1to5_S.name, T_1to5_S);

        Transition T_5to9_S = new Transition("T_5to9_S");
        T_5to9_S.addInputArc(P5_S, 1);
        T_5to9_S.addInputArc(F9, 1);
        T_5to9_S.addOutputArc(P9_S, 1);
        T_5to9_S.addOutputArc(F5, 1);
        this.transitions.put(T_5to9_S.name, T_5to9_S);

        Transition T_out9_S = new Transition("T_out9_S");
        T_out9_S.addInputArc(P9_S, 1);
        T_out9_S.addOutputArc(F9, 1);
        this.transitions.put(T_out9_S.name, T_out9_S);

        Transition T_5to8_S = new Transition("T_5to8_S");
        T_5to8_S.addInputArc(F8, 1);
        T_5to8_S.addInputArc(P5_S, 1);
        T_5to8_S.addOutputArc(P8_S, 1);
        T_5to8_S.addOutputArc(F5, 1);
        this.transitions.put(T_5to8_S.name, T_5to8_S);

        Transition T_out8_S = new Transition("T_out8_S");
        T_out8_S.addInputArc(P8_S, 1);
        T_out8_S.addOutputArc(F8, 1);
        this.transitions.put(T_out8_S.name, T_out8_S);

        Transition T_in9_N = new Transition("T_in9_N");
        T_in9_N.addInputArc(F9, 1);
        T_in9_N.addOutputArc(P9_N, 1);
        this.transitions.put(T_in9_N.name, T_in9_N);

        Transition T_9to6_N = new Transition("T_9to6_N");
        T_9to6_N.addInputArc(P9_N);
        T_9to6_N.addInputArc(F1F6);
        T_9to6_N.addInputArc(F6);
        T_9to6_N.addOutputArc(F9);
        T_9to6_N.addOutputArc(P6_N);
        this.transitions.put(T_9to6_N.name, T_9to6_N);

        Transition T_out2_N = new Transition("T_out2_N");
        T_out2_N.addInputArc(P2_N, 1);
        T_out2_N.addOutputArc(F2, 1);
        this.transitions.put(T_out2_N.name, T_out2_N);

        Transition T_in10_N = new Transition("T_in10_N");
        T_in10_N.addInputArc(F10, 1);
        T_in10_N.addOutputArc(P10_N, 1);
        this.transitions.put(T_in10_N.name, T_in10_N);

        Transition T_10to6_N = new Transition("T_10to6_N");
        T_10to6_N.addInputArc(P10_N, 1);
        T_10to6_N.addInputArc(F6, 1);
        T_10to6_N.addInputArc(F1F6, 1);
        T_10to6_N.addOutputArc(P6_N, 1);
        T_10to6_N.addOutputArc(F10, 1);
        this.transitions.put(T_10to6_N.name, T_10to6_N);

        Transition T_6to2_N = new Transition("T_6to2_N");
        T_6to2_N.addInputArc(F2, 1);
        T_6to2_N.addInputArc(P6_N, 1);
        T_6to2_N.addOutputArc(F1F6, 1);
        T_6to2_N.addOutputArc(F6, 1);
        T_6to2_N.addOutputArc(P2_N, 1);
        this.transitions.put(T_6to2_N.name, T_6to2_N);

        Transition T_in3_S = new Transition("T_in3_S");
        T_in3_S.addInputArc(F3, 1);
        T_in3_S.addOutputArc(P3_S, 1);
        this.transitions.put(T_in3_S.name, T_in3_S);

        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(P3_S, 1);
        T_3to7_S.addInputArc(F7, 1);
        T_3to7_S.addOutputArc(P7_S, 1);
        T_3to7_S.addOutputArc(F3, 1);
        this.transitions.put(T_3to7_S.name, T_3to7_S);

        Transition T_7to11_S = new Transition("T_7to11_S");
        T_7to11_S.addInputArc(P7_S, 1);
        T_7to11_S.addInputArc(F11, 1);
        T_7to11_S.addOutputArc(F7, 1);
        T_7to11_S.addOutputArc(P11_S, 1);
        this.transitions.put(T_7to11_S.name, T_7to11_S);

        Transition T_out11_S = new Transition("T_out11_S");
        T_out11_S.addInputArc(P11_S, 1);
        T_out11_S.addOutputArc(F11, 1);
        this.transitions.put(T_out11_S.name, T_out11_S);

        Transition T_in11_N = new Transition("T_in11_N");
        T_in11_N.addInputArc(F11, 1);
        T_in11_N.addOutputArc(P11_N, 1);
        this.transitions.put(T_in11_N.name, T_in11_N);

        Transition T_11to7_N = new Transition("T_11to7_N");
        T_11to7_N.addInputArc(P11_N, 1);
        T_11to7_N.addInputArc(F7, 1);
        T_11to7_N.addOutputArc(F11, 1);
        T_11to7_N.addOutputArc(P7_N, 1);
        this.transitions.put(T_11to7_N.name, T_11to7_N);

        Transition T_7to3_N = new Transition("T_7to3_N");
        T_7to3_N.addInputArc(P7_N, 1);
        T_7to3_N.addInputArc(F3, 1);
        T_7to3_N.addOutputArc(P3_N, 1);
        T_7to3_N.addOutputArc(F7, 1);
        this.transitions.put(T_7to3_N.name, T_7to3_N);

        Transition T_out3_N = new Transition("T_out3_N");
        T_out3_N.addInputArc(P3_N, 1);
        T_out3_N.addOutputArc(F3, 1);
        this.transitions.put(T_out3_N.name, T_out3_N);

        Transition T_3to4_S = new Transition("T_3to4_S");
        T_3to4_S.addInputArc(F4, 1);
        T_3to4_S.addInputArc(F1F6, 2);
        T_3to4_S.addInputArc(P3_S, 1);
        T_3to4_S.addOutputArc(F3, 1);
        T_3to4_S.addOutputArc(P4_S, 1);
        T_3to4_S.addOutputArc(F1F6, 2);
        this.transitions.put(T_3to4_S.name, T_3to4_S);

        Transition T_out4_S = new Transition("T_out4_S");
        T_out4_S.addInputArc(P4_S, 1);
        T_out4_S.addOutputArc(F4, 1);
        this.transitions.put(T_out4_S.name, T_out4_S);

        Transition T_in4_N = new Transition("T_in4_N");
        T_in4_N.addInputArc(F4, 1);
        T_in4_N.addOutputArc(P4_N, 1);
        this.transitions.put(T_in4_N.name, T_in4_N);

        Transition T_4to3_N = new Transition("T_4to3_N");
        T_4to3_N.addInputArc(P4_N, 1);
        T_4to3_N.addInputArc(F1F6, 2);
        T_4to3_N.addInputArc(F3, 1);
        T_4to3_N.addOutputArc(F4, 1);
        T_4to3_N.addOutputArc(P3_N, 1);
        T_4to3_N.addOutputArc(F1F6, 2);
        this.transitions.put(T_4to3_N.name, T_4to3_N);
    }

    @Override
    public void addTrain(String trainName, int entryTrackSection, int destinationTrackSection)
            throws IllegalArgumentException, IllegalStateException {

        Train existing = this.trains.get(trainName);

        if (existing != null && existing.isInCorridor()) {
            throw new IllegalArgumentException("Train name " + trainName + " is already in use.");
        }

        // Determine train's direction
        String direction = "";

        if (SOUTH_ENTRY_SECTIONS.contains(entryTrackSection)) {
            direction = "S";
        } else if (NORTH_ENTRY_SECTIONS.contains(entryTrackSection)) {
            direction = "N";
        }

        // Get train's route
        int[] route = findRoute(entryTrackSection, destinationTrackSection);
        if (route == null) {
            throw new IllegalArgumentException("No valid path from entry " + entryTrackSection
                    + " to destination " + destinationTrackSection + ".");
        }

        // Get entry transition to fire
        String entryTransitionName = "T_" + "in" + entryTrackSection + "_" + direction;
        Transition entryTransition = this.transitions.get(entryTransitionName);

        // Check and fire entry transition
        if (!entryTransition.fire()) {
            throw new IllegalStateException("Train section already occupied.");
        }

        // Add train record
        this.trains.put(trainName, new Train(trainName, direction, route));
    }

    @Override
    public int moveTrains(String[] trainNames) throws IllegalArgumentException {
        if (trainNames == null) {
            throw new IllegalArgumentException("Train names cannot be null.");
        }

        LinkedHashSet<String> trainsToMove = new LinkedHashSet<>();

        // Check train names
        for (String trainName : trainNames) {
            Train existing = this.trains.get(trainName);

            if (existing == null) {
                throw new IllegalArgumentException("Train " + trainName + " does not exist");
            }

            if (!existing.isInCorridor()) {
                throw new IllegalArgumentException("Train " + trainName + " is not in the railway corridor.");
            }

            trainsToMove.add(trainName);
        }

        int trainsMoved = 0;

        // Trains at destinations exit here
        for (String trainName : trainsToMove) {
            Train train = this.trains.get(trainName);

            if (train.atDestination()) {
                if (this.transitions.get(train.nextTransitionName()).fire()) {
                    train.proceed();
                    trainsMoved += 1;
                }
            }
        }

        // Holds trains blocked by more than their next section free place
        Set<String> blockedThisStep = new HashSet<>();

        // Count how many trains are heading to each section
        HashMap<Integer, Integer> trainsHeadingFor = new HashMap<>();

        for (String trainName : trainsToMove) {
            Train train = this.trains.get(trainName);

            if (!train.isInCorridor()) {
                continue;
            }
            
            Transition t = this.transitions.get(train.nextTransitionName());

            if (t.isEnabledIgnoring("F" + train.nextSection())) {
                trainsHeadingFor.merge(train.nextSection(), 1, Integer::sum);
            } else {
                // If train is blocked by anything other than its next section free
                // place
                blockedThisStep.add(trainName);
            }
        }

        // Fire trains in list order
        for (String trainName : trainsToMove) {
            Train train = this.trains.get(trainName);

            // Skip trains who already exited
            if (!train.isInCorridor() || blockedThisStep.contains(trainName)) {
                continue;
            }
            // same section deadlock
            if (trainsHeadingFor.get(train.nextSection()) > 1) {
                continue;
            }

            if (this.transitions.get(train.nextTransitionName()).fire()) {
                train.proceed();
                trainsMoved += 1;
            }
        }

        return trainsMoved;
    }

    @Override
    public String getSection(int trackSection) throws IllegalArgumentException {
        if (trackSection < 1 || trackSection > 11) {
            throw new IllegalArgumentException("Track section " + trackSection + " does not exist.");
        }

        for (Train t : this.trains.values()) {
            if (t.currentSection() == trackSection) {
                return t.name;
            }
        }

        return null;
    }

    @Override
    public int getTrain(String trainName) throws IllegalArgumentException {
        Train train = this.trains.get(trainName);

        if (train == null) {
            throw new IllegalArgumentException("Train " + trainName + " does not exist.");
        }

        return train.currentSection();
    }
}

/*** Train records */
class Train {
    String name;
    String direction;
    int[] route;
    int position;

    Train(String name, String direction, int[] route) {
        this.name = name;
        this.direction = direction;
        this.route = route;
        this.position = 0;
    }

    public boolean isInCorridor() {
        return this.position != -1;
    }

    public boolean atDestination() {
        return this.position == this.route.length - 1;
    }

    public int currentSection() {
        return isInCorridor() ? this.route[this.position] : -1;
    }

    public int nextSection() {
        int next = this.position + 1;
        if (this.position < 0 || next >= this.route.length) {
            return -1;
        }
        return this.route[next];
    }

    public void proceed() {
        if (atDestination()) {
            this.position = -1;
        } else {
            this.position += 1;
        }
    }

    public String nextTransitionName() {
        int current = currentSection();

        if (atDestination()) {
            return "T_out" + current + "_" + this.direction;
        }

        return "T_" + current + "to" + this.route[this.position + 1] + "_" + this.direction;
    }
}

/** Node introduces a common type for Place and Transition. */
class Node {
    String name;

    Node(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

/** Place represents a place in the petri net. */
class Place extends Node {
    int tokenCount;

    Place(String name, int tokenCount) {
        super(name);
        this.tokenCount = tokenCount;
    }

    public void addTokens(int tokenCount) throws IllegalArgumentException {
        if (tokenCount < 0) {
            throw new IllegalArgumentException("Add: token count cannot be negative");
        }
        this.tokenCount += tokenCount;
    }

    public void removeTokens(int tokenCount) throws IllegalArgumentException {
        if (tokenCount < 0) {
            throw new IllegalArgumentException("Arg Error: token count cannot be negative");
        }

        if (this.tokenCount - tokenCount < 0) {
            throw new IllegalArgumentException("State Error: place doesn't have enough tokens to consume");
        }

        this.tokenCount -= tokenCount;
    }

}

/** Transition represents a transition in a petri net. */
class Transition extends Node {
    HashMap<Place, Integer> inputArcs; // Integer represents arc's weight
    HashMap<Place, Integer> outputArcs;

    Transition(String name) {
        super(name);
        this.inputArcs = new HashMap<Place, Integer>();
        this.outputArcs = new HashMap<Place, Integer>();
    }

    /** Add place as input arc with weight 1 */
    public void addInputArc(Place place) {
        this.inputArcs.put(place, 1);
    }

    /**
     * Add input arc from place to this transition with weight.
     * 
     * @param place  the place to connect to this transition
     * @param weight the weight to activate transition
     */
    public void addInputArc(Place place, Integer weight) {
        this.inputArcs.put(place, weight);
    }

    /** Add place as output arc with weight 1 */
    public void addOutputArc(Place place) {
        this.outputArcs.put(place, 1);
    }

    /**
     * Add output arc from this transition to place with weight.
     * 
     * @param place  the place for the transition to connect to
     * @param weight the weight to activate transition
     */
    public void addOutputArc(Place place, Integer weight) {
        this.outputArcs.put(place, weight);
    }

    /** Checks if there are enought tokens in input arcs to fire */
    public boolean isEnabled() {
        for (Place p : inputArcs.keySet()) {
            if (p.tokenCount < inputArcs.get(p)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Like isEnabled, but ignores the given place like the target section's free
     * place).
     */
    public boolean isEnabledIgnoring(String placeName) {
        for (Place p : inputArcs.keySet()) {
            if (!p.name.equals(placeName) && p.tokenCount < inputArcs.get(p)) {
                return false;
            }
        }
        return true;
    }

    /** Consume all input arc tokens and add tokens to output arc places */
    public boolean fire() {
        if (!isEnabled()) {
            return false;
        }

        Set<Place> inputPlaces = inputArcs.keySet();

        // Remove all tokens in input places
        for (Place p : inputPlaces) {
            int pWeight = inputArcs.get(p);
            p.removeTokens(pWeight);
        }

        Set<Place> outputPlaces = outputArcs.keySet();

        // Add tokens to output places
        for (Place p : outputPlaces) {
            int pWeight = outputArcs.get(p);
            p.addTokens(pWeight);
        }

        return true;
    }
}