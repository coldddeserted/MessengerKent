package team.project.config;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import team.project.dto.event.UserCreatedEvent;

@Service
@RequiredArgsConstructor
public class UserProducer {
    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;

    public void sendUserCreated (UserCreatedEvent event) {
        kafkaTemplate.send("user-created", event);
    }
}
