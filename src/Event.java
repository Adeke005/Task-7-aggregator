import java.time.Instant;

public class Event {

    private final long userId;
    private final EventType type;
    private final Instant timestamp;

    public Event(long userId, EventType type, Instant timestamp) {
        this.userId = userId;
        this.type = type;
        this.timestamp = timestamp;
    }

    public long getUserId() {
        return userId;
    }

    public EventType getType() {
        return type;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
