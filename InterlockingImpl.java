import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;

public class InterlockingImpl implements Interlocking {
    HashMap<String, Section> trainLocations;
    HashMap<String, Section> trainDestinations;
    HashMap<Integer, Section> places;
    ArrayList<Transition> transitions;


    InterlockingImpl() {
        this.trainLocations = new HashMap<String, Section>();
        this.trainDestinations = new HashMap<String, Section>();
        this.places = new HashMap<Integer, Section>();
        this.transitions = new ArrayList<Transition>();
        buildPetriNet();
    }

    public void buildPetriNet() {
        Place P1_S = new Place("P1_S", 0);
        Place F1 = new Place("F1", 1);
        Place P5_S = new Place("P5_S", 0);
        Place P5_N = new Place("P5_N", 0);
        Place F5 = new Place("F5", 1);
        Place P9_S = new Place("P9_S", 0);
        Place P9_N = new Place("P9_N", 0);
        Place F9 = new Place("F9", 1);

        Section section1 = new Section(null, P1_S, F1);
        Section section5 = new Section(P5_N, P5_S, F5);
        Section section9 = new Section(P9_N, P9_S, F9);

        this.places.put(1, section1);
        this.places.put(5, section5);
        this.places.put(9, section9);



        Transition T_in1_S = new Transition("T_in1_S");
        T_in1_S.addInputArc(F1, 1);
        T_in1_S.addOutputArc(P1_S, 1);

        this.transitions.add(T_in1_S);

        Transition T_1to5_S = new Transition("T_1to5_S");
        T_1to5_S.addInputArc(P1_S, 1);
        T_1to5_S.addInputArc(F5, 1);
        T_1to5_S.addOutputArc(P5_S, 1);
        T_1to5_S.addOutputArc(F1, 1);

        this.transitions.add(T_1to5_S);

        Transition T_5to9_S = new Transition("T_5to9_S");
        T_5to9_S.addInputArc(P5_S, 1);
        T_5to9_S.addInputArc(F9, 1);
        T_5to9_S.addOutputArc(P9_S, 1);
        T_5to9_S.addOutputArc(F5, 1);

        this.transitions.add(T_5to9_S);

        Transition T_out9_S = new Transition("T_out9_S");
        T_out9_S.addInputArc(P9_S, 1);
        T_out9_S.addOutputArc(F9, 1);

        this.transitions.add(T_out9_S);
    }

    @Override
    public void addTrain(String trainName, int entryTrackSection, int destinationTrackSection)
            throws IllegalArgumentException, IllegalStateException {
                Section entrySection = this.places.get(entryTrackSection);
                Section exitSection = this.places.get(destinationTrackSection);

                this.trainLocations.put(trainName, entrySection);
                this.trainDestinations.put(trainName, exitSection);

                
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

    public void addInputArc(Place place, Integer weight) {
        this.inputArcs.put(place, weight);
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