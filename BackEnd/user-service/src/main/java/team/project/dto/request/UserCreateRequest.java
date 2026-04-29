package team.project.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateRequest {
    private String firstName;

    private String username;

    private String email;

    private String password;
}
