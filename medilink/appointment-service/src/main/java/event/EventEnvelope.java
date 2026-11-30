package event;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public record EventEnvelope(
        String eventId,
        String type,
        int version,
        Instant occurredAt,
        Map<String, Object> payload) {

    public static EventEnvelope of(String type, Map<String, Object> payload) {
        return new EventEnvelope(UUID	.randomUUID().toString(), type, 1, Instant.now(), payload);
    }
}