package team.project.dto.event;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdatedEvent {
    private String firstName;

    private String lastName;

    private String email;

    private String avatarUrl;

    private String bio;

    private Integer age;
}