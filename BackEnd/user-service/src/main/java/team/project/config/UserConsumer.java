package team.project.config;

import lombok.AllArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import team.project.dto.event.UserCreatedEvent;
import team.project.dto.event.UserUpdatedEvent;
import team.project.dto.request.UserCreateRequest;
import team.project.facade.UserFacade;

@Service
@AllArgsConstructor
public class UserConsumer {
    private final UserFacade userFacade;

    @KafkaListener(
            topics = "user-created",
            groupId = "user-group",
            properties = {"spring.json.value.default.type=team.project.dto.event.UserCreatedEvent"}
    )
    public void userRegister(UserCreatedEvent event) {
        UserCreateRequest request = new UserCreateRequest();
        request.setFirstName(event.getFirstName());
        request.setUsername(event.getUsername());
        request.setEmail(event.getEmail());
        request.setPassword(event.getPassword());

        userFacade.create(request);
    }

    @KafkaListener(topics = "user-updated", groupId = "user-group")
    public void userUpdate(UserUpdatedEvent event) {
        System.out.println("Update user: " + event);
    }
}