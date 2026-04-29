package team.project.config;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import team.project.dto.event.UserCreatedEvent;
import team.project.dto.event.UserUpdatedEvent;

@Service
@RequiredArgsConstructor
public class AuthenticationProducer {
    private final KafkaTemplate<String, UserCreatedEvent> kafkaCreatedEvent;
    private final KafkaTemplate<String, UserUpdatedEvent> kafkaUpdatedEvent;

    public void sendUserCreated (UserCreatedEvent event) {
        kafkaCreatedEvent.send("user-created", event);
    }

    public void sendUserUpdated (UserUpdatedEvent event) {
        kafkaUpdatedEvent.send("user-updated", event);
    }
}
