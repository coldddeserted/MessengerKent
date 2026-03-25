package team.project.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateRequest {
    private String firstName;

    private String lastName;

    private String email;

    private String avatarUrl;

    private String bio;

    private Integer age;
}
