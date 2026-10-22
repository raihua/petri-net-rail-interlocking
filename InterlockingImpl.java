import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class InterlockingImpl implements Interlocking {

    @Override
    public void addTrain(String trainName, int entryTrackSection, int destinationTrackSection)
            throws IllegalArgumentException, IllegalStateException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addTrain'");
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

class Place {
    String name;
    int tokenCount;

    Place(String name, int tokenCount) {
        this.name = name;
        this.tokenCount = tokenCount;
    }

    public void addTokens(int tokenCount) throws IllegalArgumentException {
        if (tokenCount < 0) {
            throw new IllegalArgumentException("Add: token count cannot be negative");
        }
        this.tokenCount += tokenCount;
    }

    public void removeTokens(int tokenCount) throws IllegalArgumentException {
        if (this.tokenCount - tokenCount < 0) {
            throw new IllegalArgumentException("State Error: place doesn't have enough tokens to consume");
        }

        if (tokenCount < 0) {
            throw new IllegalArgumentException("Arg Error: token count cannot be negative");
        }

        this.tokenCount -= tokenCount;
    }

}

class Transition {
    String name;
    HashMap<Place, Integer> inputArcs;
    HashMap<Place, Integer> outputArcs;
    boolean isEnabled;

    Transition(String name, HashMap<Place, Integer> inputArcs, HashMap<Place, Integer> outputArcs) {
        this.name = name;
        this.inputArcs = inputArcs;
        this.outputArcs = outputArcs;
        this.isEnabled = false;
    }

    public boolean isEnabled() {
        Set<Place> inputPlaces = inputArcs.keySet();

        for (Place p : inputPlaces) {
            if (p.tokenCount != inputArcs.get(p)) {
                this.isEnabled = false;
                return false;
            }
        }

        this.isEnabled = true;
        return true;
    }

    public void fire() {
        if (!isEnabled()) {
            return;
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
    }
}