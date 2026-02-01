import java.util.*;
import java.util.stream.Collector;

public class EventAggregator {

    public static Map<Long, Map<EventType, List<Event>>> aggregate(List<Event> events) {

        Map<Long, Map<EventType, List<Event>>> result =
                events.stream().collect(
                        Collector.of(
                                HashMap::new,
                                EventAggregator::accumulate,
                                EventAggregator::combine
                        )
                );


        result.values().forEach(
                byType -> byType.values().forEach(
                        list -> list.sort(Comparator.comparing(Event::getTimestamp))
                )
        );

        return result;
    }

    private static void accumulate(
            Map<Long, Map<EventType, List<Event>>> map,
            Event event
    ) {
        map
                .computeIfAbsent(event.getUserId(), id -> new HashMap<>())
                .computeIfAbsent(event.getType(), t -> new ArrayList<>())
                .add(event);
    }

    private static Map<Long, Map<EventType, List<Event>>> combine(
            Map<Long, Map<EventType, List<Event>>> left,
            Map<Long, Map<EventType, List<Event>>> right
    ) {
        right.forEach((userId, rightTypes) ->
                left.merge(
                        userId,
                        rightTypes,
                        (leftTypes, rt) -> {
                            rt.forEach((type, events) ->
                                    leftTypes
                                            .computeIfAbsent(type, t -> new ArrayList<>())
                                            .addAll(events)
                            );
                            return leftTypes;
                        }
                )
        );
        return left;
    }
}
