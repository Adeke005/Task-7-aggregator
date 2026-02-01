import java.time.Instant;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        List<Event> events = List.of(
                new Event(1, EventType.LOGIN, Instant.parse("2024-01-01T10:00:00Z")),
                new Event(1, EventType.LOGIN, Instant.parse("2024-01-01T09:00:00Z")),
                new Event(1, EventType.LOGOUT, Instant.parse("2024-01-01T11:00:00Z")),
                new Event(2, EventType.LOGIN, Instant.parse("2024-01-02T08:00:00Z"))
        );

        Map<Long, Map<EventType, List<Event>>> result =
                EventAggregator.aggregate(events);

        System.out.println(result);
    }
}
