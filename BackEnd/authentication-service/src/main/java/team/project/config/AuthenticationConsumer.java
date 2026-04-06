package team.project.config;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import team.project.dto.event.UserCreatedEvent;
import team.project.dto.event.UserUpdatedEvent;

@Service
public class AuthenticationConsumer {
    @KafkaListener(topics = "user-created", groupId = "user-group")
    public void userRegister(UserCreatedEvent event) {
        System.out.println("New user: " + event);
    }

    @KafkaListener(topics = "user-update", groupId = "user-group")
    public void userUpdate(UserUpdatedEvent event) {
        System.out.println("Update user: " + event);
    }
}