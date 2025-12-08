public class GameState {

    private int talkingPoints = 0;
    private boolean princessAccess = false;

    // Add or subtract talking points
    public void addTalkingPoints(int amount) {
        talkingPoints += amount;

        // Prevent negative totals
        if (talkingPoints < 0) {
            talkingPoints = 0;
        }
    }

    // Get total talking points
    public int totalTalkingPoints() {
        return talkingPoints;
    }

    // Check princess access flag
    public boolean hasPrincessAccess() {
        return princessAccess;
    }

    // Unlock princess access
    public void unlockPrincessAccess() {
        princessAccess = true;
    }
}

