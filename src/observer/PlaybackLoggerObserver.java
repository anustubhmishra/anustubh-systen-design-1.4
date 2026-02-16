package observer;

import java.util.Date;

public class PlaybackLoggerObserver implements PlayerObserver {
    @Override
    public void update(String message) {
        System.out.println("[LOG] " + new Date() + " - " + message);
    }
}
