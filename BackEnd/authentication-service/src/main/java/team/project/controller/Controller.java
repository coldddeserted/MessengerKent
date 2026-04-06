package team.project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import team.project.config.AuthenticationProducer;
import team.project.dto.event.UserCreatedEvent;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class Controller {
    private final AuthenticationProducer producer;
    @PostMapping
    public void create(UserCreatedEvent event) {
        producer.sendUserCreated(event);
    }
}
