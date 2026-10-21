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
        try {
            if (tokenCount < 0) {
                throw new IllegalArgumentException("Add: token count cannot be negative");
            }
            this.tokenCount += tokenCount;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeTokens(int tokenCount) throws IllegalStateException {
        try {
            if (tokenCount - this.tokenCount < 0) {
                throw new IllegalArgumentException("State Error: place doesn't have enough tokens to consume");
            }

            if (tokenCount < 0) {
                throw new IllegalArgumentException("Arg Error: token count cannot be negative");
            }

            this.tokenCount -= tokenCount;
        } catch (Exception e) {
            e.printStackTrace(); 
        }
    }
}