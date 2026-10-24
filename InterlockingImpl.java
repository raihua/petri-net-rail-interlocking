import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class InterlockingImpl implements Interlocking {
    HashMap<Integer, Section> intToSection;
    ArrayList<Transition> transitions;
    HashMap<String, Integer> trainNameToInt;


    InterlockingImpl() {
        this.intToSection = new HashMap<>();
        this.transitions = new ArrayList<>();
        buildPetriNet();
    }

    public void buildPetriNet() {
        
        Place P3_S = new Place("P3_S", 0);
        Place P7_S = new Place("P7_S", 0);
        Place P11_S = new Place("P11_S", 0);
        Place F3 = new Place("F3", 1);
        Place F7 = new Place("F7", 1);
        Place F11 = new Place("F11", 1);

        Section section3 = new Section(null, P3_S, F3);
        Section section7 = new Section(null, P7_S, F7);
        Section section11 = new Section(null, P11_S, F11);

        this.intToSection.put(3, section3);
        this.intToSection.put(7, section7);
        this.intToSection.put(11, section11);

        Transition T_in3_S = new Transition("T_in3_S");
        T_in3_S.addInputArc(F3);
        T_in3_S.addOutputArc(P3_S);

        Transition T_3to7_S = new Transition("T_3to7_S");
        T_3to7_S.addInputArc(F7);
        T_3to7_S.addOutputArc(P7_S);

        Transition T_7to11_S = new Transition("T_7to11_S");
        T_7to11_S.addInputArc(F11);
        T_7to11_S.addOutputArc(P11_S);

        Transition T_out11_S = new Transition("T_out11_S");
        T_out11_S.addInputArc(P11_S);
        T_out11_S.addOutputArc(F11);


        // Place P1_S = new Place("P1_S", 0);
        // Place F1 = new Place("F1", 1);
        // Place P2_N = new Place("P2_N", 0);
        // Place F2 = new Place("F2", 1);
        // Place P3_S = new Place("P3_S", 0);
        // Place P3_N = new Place("P3_N", 0);
        // Place F3 = new Place("F3", 1);
        // Place P4_S = new Place("P4_S", 0);
        // Place P4_N = new Place("P4_N", 0);
        // Place F4 = new Place("F4", 1);
        // Place P5_S = new Place("P5_S", 0);
        // Place P5_N = new Place("P5_N", 0);
        // Place F5 = new Place("F5", 1);
        // Place P6_N = new Place("P6_N",0);
        // Place F6 = new Place("F6", 1);
        // Place P7_S = new Place("P7_S", 0);
        // Place P7_N = new Place("P7_N", 0);
        // Place F7 = new Place("F7", 1);
        // Place P8_S = new Place("P8_S", 0);
        // Place F8 = new Place("F8", 1);
        // Place P9_S = new Place("P9_S", 0);
        // Place P9_N = new Place("P9_N", 0);
        // Place F9 = new Place("F9", 1);
        // Place P10_N = new Place("P10_N", 0);
        // Place F10 = new Place("F10", 1);
        // Place P11_S = new Place("P11_S", 0);
        // Place P11_N = new Place("P11_N", 0);
        // Place F11 = new Place("F11", 1);
        // Place F1F6 = new Place("F1_F6", 2);
        // Place L_3_11 = new Place("L_3_11", 1);


        // Section section1 = new Section(null, P1_S, F1);
        // Section section2 = new Section(P2_N, null, F2);
        // Section section3 = new Section(P3_N, P3_S, F3);
        // Section section4 = new Section(P4_N, P4_S, F4);
        // Section section5 = new Section(P5_N, P5_S, F5);
        // Section section6 = new Section(P6_N, null, F6);
        // Section section7 = new Section(P7_N, P7_S, F7);
        // Section section8 = new Section(null, P8_S, F8);
        // Section section9 = new Section(P9_N, P9_S, F9);
        // Section section10 = new Section(P10_N, null, F10);
        // Section section11 = new Section(P11_N, P11_S, F11);

        // this.places.put(1, section1);
        // this.places.put(2, section2);
        // this.places.put(3, section3);
        // this.places.put(4, section4);
        // this.places.put(5, section5);
        // this.places.put(6, section6);
        // this.places.put(7, section7);
        // this.places.put(8, section8);
        // this.places.put(9, section9);
        // this.places.put(10, section10);
        // this.places.put(11, section11);
        // this.crossingFree = F1F6;


        // Transition T_in1_S = new Transition("T_in1_S");
        // T_in1_S.addInputArc(F1F6, 1);
        // T_in1_S.addInputArc(F1, 1);
        // T_in1_S.addOutputArc(P1_S, 1);
        // this.transitions.add(T_in1_S);

        // Transition T_1to5_S = new Transition("T_1to5_S");
        // T_1to5_S.addInputArc(P1_S, 1);
        // T_1to5_S.addInputArc(F5, 1);
        // T_1to5_S.addOutputArc(P5_S, 1);
        // T_1to5_S.addOutputArc(F1, 1);
        // T_1to5_S.addOutputArc(F1F6, 1);
        // this.transitions.add(T_1to5_S);

        // Transition T_5to9_S = new Transition("T_5to9_S");
        // T_5to9_S.addInputArc(P5_S, 1);
        // T_5to9_S.addInputArc(F9, 1);
        // T_5to9_S.addOutputArc(P9_S, 1);
        // T_5to9_S.addOutputArc(F5, 1);
        // this.transitions.add(T_5to9_S);

        // Transition T_out9_S = new Transition("T_out9_S");
        // T_out9_S.addInputArc(P9_S, 1);
        // T_out9_S.addOutputArc(F9, 1);
        // this.transitions.add(T_out9_S);

        // Transition T_5to8_S = new Transition("T_5to8_S"); 
        // T_5to8_S.addInputArc(F8, 1);
        // T_5to8_S.addInputArc(P5_S, 1);
        // T_5to8_S.addOutputArc(P8_S, 1);
        // T_5to8_S.addOutputArc(F5, 1);
        // this.transitions.add(T_5to8_S);

        // Transition T_out8_S = new Transition("T_out8_S");
        // T_out8_S.addInputArc(P8_S, 1);
        // T_out8_S.addOutputArc(F8, 1);
        // this.transitions.add(T_out8_S);

        // Transition T_in9_N = new Transition("T_in9_N");
        // T_in9_N.addInputArc(F9, 1);
        // T_in9_N.addOutputArc(P9_N, 1);
        // this.transitions.add(T_in9_N);

        // Transition T_9to5_N = new Transition("T_9to5_N");
        // T_9to5_N.addInputArc(F5, 1);
        // T_9to5_N.addInputArc(P9_N,1);
        // T_9to5_N.addOutputArc(F9, 1);
        // T_9to5_N.addOutputArc(P5_N, 1);
        // this.transitions.add(T_9to5_N);

        // Transition T_5to2_N = new Transition("T_5to2_N");
        // T_5to2_N.addInputArc(P5_N, 1);
        // T_5to2_N.addInputArc(F2, 1);
        // T_5to2_N.addOutputArc(F5, 1);
        // T_5to2_N.addOutputArc(P2_N, 1);
        // this.transitions.add(T_5to2_N);

        // Transition T_out2_N = new Transition("T_out2_N");
        // T_out2_N.addInputArc(P2_N, 1);
        // T_out2_N.addOutputArc(F2, 1);
        // this.transitions.add(T_out2_N);

        // Transition T_in10_N = new Transition("T_in10_N");
        // T_in10_N.addInputArc(F10, 1);
        // T_in10_N.addOutputArc(P10_N, 1);
        // this.transitions.add(T_in10_N);

        // Transition T_10to6_N = new Transition("T_10to6_N");
        // T_10to6_N.addInputArc(P10_N, 1);
        // T_10to6_N.addInputArc(F6, 1);
        // T_10to6_N.addInputArc(F1F6, 1);
        // T_10to6_N.addOutputArc(P6_N, 1);
        // T_10to6_N.addOutputArc(F10, 1);
        // this.transitions.add(T_10to6_N);

        // Transition T_6to2_N = new Transition("T_6to2_N");
        // T_6to2_N.addInputArc(F2, 1);
        // T_6to2_N.addInputArc(P6_N, 1);
        // T_6to2_N.addOutputArc(F1F6, 1);
        // T_6to2_N.addOutputArc(F6, 1);
        // T_6to2_N.addOutputArc(P2_N, 1);
        // this.transitions.add(T_6to2_N);

        // Transition T_in3_S = new Transition("T_in3_S");
        // T_in3_S.addInputArc(F3, 1);
        // T_in3_S.addInputArc(L_3_11, 1);
        // T_in3_S.addOutputArc(P3_S, 1);
        // this.transitions.add(T_in3_S);

        // Transition T_3to7_S = new Transition("T_3to7_S");
        // T_3to7_S.addInputArc(P3_S, 1);
        // T_3to7_S.addInputArc(F7, 1);
        // T_3to7_S.addOutputArc(P7_S, 1);
        // T_3to7_S.addOutputArc(F3, 1);
        // this.transitions.add(T_3to7_S);

        // Transition T_7to11_S = new Transition("T_7to11_S");
        // T_7to11_S.addInputArc(P7_S, 1);
        // T_7to11_S.addInputArc(F11, 1);
        // T_7to11_S.addOutputArc(F7, 1);
        // T_7to11_S.addOutputArc(P11_S, 1);
        // this.transitions.add(T_7to11_S);

        // Transition T_out11_S = new Transition("T_out11_S");
        // T_out11_S.addInputArc(P11_S, 1);
        // T_out11_S.addOutputArc(L_3_11, 1);
        // T_out11_S.addOutputArc(F11, 1);
        // this.transitions.add(T_out11_S);

        // Transition T_in11_N = new Transition("T_in11_N");
        // T_in11_N.addInputArc(F11, 1);
        // T_in11_N.addInputArc(L_3_11, 1);
        // T_in11_N.addOutputArc(P11_N, 1);
        // this.transitions.add(T_in11_N);

        // Transition T_11to7_N = new Transition("T_11to7_N");
        // T_11to7_N.addInputArc(P11_N, 1);
        // T_11to7_N.addInputArc(F7, 1);
        // T_11to7_N.addOutputArc(F11, 1);
        // T_11to7_N.addOutputArc(P7_N, 1);
        // this.transitions.add(T_11to7_N);

        // Transition T_7to3_N = new Transition("T_7to3_N");
        // T_7to3_N.addInputArc(P7_N, 1);
        // T_7to3_N.addInputArc(F3, 1);
        // T_7to3_N.addOutputArc(P3_N, 1);
        // T_7to3_N.addOutputArc(F7, 1);
        // this.transitions.add(T_7to3_N);

        // Transition T_out3_N = new Transition("T_out3_N");
        // T_out3_N.addInputArc(P3_N, 1);
        // T_out3_N.addOutputArc(F3, 1);
        // T_out3_N.addOutputArc(L_3_11, 1);
        // this.transitions.add(T_out3_N);

        // Transition T_3to4_S = new Transition("T_3to4_S");
        // T_3to4_S.addInputArc(F4, 1);
        // T_3to4_S.addInputArc(F1F6, 2);
        // T_3to4_S.addInputArc(P3_S, 1);
        // T_3to4_S.addOutputArc(L_3_11, 1);   
        // T_3to4_S.addOutputArc(F3, 1);
        // T_3to4_S.addOutputArc(P4_S, 1);
        // this.transitions.add(T_3to4_S);

        // Transition T_out4_S = new Transition("T_out4_S");
        // T_out4_S.addInputArc(P4_S, 1);
        // T_out4_S.addOutputArc(F1F6, 2);
        // T_out4_S.addOutputArc(F4, 1);
        // this.transitions.add(T_out4_S);

        // Transition T_in4_N = new Transition("T_in4_N");
        // T_in4_N.addInputArc(F4, 1);
        // T_in4_N.addOutputArc(P4_N, 1);
        // this.transitions.add(T_in4_N);

        // Transition T_4to3_N = new Transition("T_4to3_N");
        // T_4to3_N.addInputArc(P4_N, 1);
        // T_4to3_N.addInputArc(F1F6, 2);
        // T_4to3_N.addInputArc(L_3_11, 1);
        // T_4to3_N.addInputArc(F3, 1);
        // T_4to3_N.addOutputArc(F4, 1);
        // T_4to3_N.addOutputArc(P3_N, 1);
        // T_4to3_N.addOutputArc(F1F6, 2);
        // this.transitions.add(T_4to3_N);

        
    }

    @Override
    public void addTrain(String trainName, int entryTrackSection, int destinationTrackSection)
            throws IllegalArgumentException, IllegalStateException {
                if (this.trainNameToInt.containsKey(trainName)) {
                    throw new IllegalArgumentException();
                }

                Train train1 = new Train(trainName, entryTrackSection, destinationTrackSection);

                // Get the entry transition to add token.
                Transition entryTransition = null;

                for (Transition t: this.transitions) {
                    t.inputArcs.get(entryTrackSection);
                    t.outputArcs.get(destinationTrackSection);
                }
                trainToSectionInt.put(t, entryTrackSection);
    }

    @Override
    public int moveTrains(String[] trainNames) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moveTrains'");
    }

    @Override
    public String getSection(int trackSection) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSection'");
    }

    @Override
    public int getTrain(String trainName) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTrain'");
    }
}

class Train {
    String name;
    int entryTrackSection;
    int destinationTrackSection;

    Train(String name, int entryTrackSection, int destinationTrackSection) {
        this.name = name;
        this.entryTrackSection = entryTrackSection;
        this.destinationTrackSection = destinationTrackSection;
    }
}

class Section {
    Place northPlace;
    Place southPlace;
    Place freePlace;

    Section(Place northPlace, Place southPlace, Place freePlace) {
        this.northPlace = northPlace;
        this.southPlace = southPlace;
        this.freePlace = freePlace;
    }
}

class Node {
    String name;

    Node(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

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

class Transition extends Node {
    HashMap<Place, Integer> inputArcs;
    HashMap<Place, Integer> outputArcs;

    Transition(String name) {
        super(name);
        this.inputArcs = new HashMap<Place, Integer>();
        this.outputArcs = new HashMap<Place, Integer>();
    }


    public void addInputArc(Place place) {
        this.inputArcs.put(place, 1);
    }

    public void addInputArc(Place place, Integer weight) {
        this.inputArcs.put(place, weight);
    }

    public void addOutputArc(Place place) {
        this.outputArcs.put(place, 1);
    }

    public void addOutputArc(Place place, Integer weight) {
        this.outputArcs.put(place, weight);
    }

    public boolean isEnabled() {
        Set<Place> inputPlaces = inputArcs.keySet();

        for (Place p : inputPlaces) {
            if (p.tokenCount < inputArcs.get(p)) {
                return false;
            }
        }

        return true;
    }

    public boolean fire() {
        if (!isEnabled()) {
            return false;
        }

        Set<Place> inputPlaces = inputArcs.keySet();

        for (Place p : inputPlaces) {
            int pWeight = inputArcs.get(p);
            p.removeTokens(pWeight);
        }

        Set<Place> outputPlaces = outputArcs.keySet();


        for (Place p : outputPlaces) {
            int pWeight = outputArcs.get(p);
            p.addTokens(pWeight);
        }

        return true;
    }
}