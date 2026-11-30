package event;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import config.RabbitConfig;

@Component
public class EventPublisher {

    public record Outgoing(String routingKey, EventEnvelope envelope) {}

    private final RabbitTemplate rabbitTemplate;

    public EventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void publish(Outgoing out) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, out.routingKey(), out.envelope());
    }
}