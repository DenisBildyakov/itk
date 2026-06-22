import java.util.Stack;

public class CustomStringBuilder {

    private Stack<Snapshot> history = new Stack<>();
    private String currentState;

    public CustomStringBuilder append(String str) {
        saveSnapshot();
        currentState = new String(currentState + str);
        return this;
    }

    private void saveSnapshot() {
        history.push(new Snapshot(currentState));
    }

    public void undo() {
        if (!history.isEmpty()) {
            Snapshot prev = history.pop();
            currentState = new String(prev.getState());
        }
    }

    private final class Snapshot {
        private final String state;

        Snapshot(String str) {
            this.state = new String(str);
        }

        String getState() {
            return state;
        }
    }
}
