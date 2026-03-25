package team.project.dto.response;

import lombok.Getter;
import lombok.Setter;
import team.project.entity.User;

@Getter
@Setter
public class UserResponse {
    private Long id;

    private String username;

    private String password;

    private String firstName;

    private String lastName;

    private String email;

    private String avatarUrl;

    private String bio;

    private Integer age;

    public UserResponse(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.email = user.getEmail();
        this.avatarUrl = user.getAvatarUrl();
        this.bio = user.getBio();
        this.age = user.getAge();
    }
}