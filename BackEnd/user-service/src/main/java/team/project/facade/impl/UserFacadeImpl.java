package team.project.facade.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import team.project.dto.request.UserCreateRequest;
import team.project.dto.request.UserUpdateRequest;
import team.project.dto.response.UserResponse;
import team.project.entity.User;
import team.project.facade.UserFacade;
import team.project.service.UserService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserFacadeImpl implements UserFacade {
    private final UserService userService;

    @Override
    public void create(UserCreateRequest request) {
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        userService.create(user);
    }

    @Override
    public void delete(String username) {
        User user = userService.getUserByUsername(username);
        userService.delete(user);
    }

    @Override
    public List<User> findAll() {
        return userService.findAll();
    }

    @Override
    public UserResponse getUserByUsername(String username) {
        return new UserResponse(userService.getUserByUsername(username));
    }

    @Override
    public void update(UserUpdateRequest request, String username) {
        User user = userService.getUserByUsername(username);

        Optional.ofNullable(request.getFirstName())
                .ifPresent(user::setFirstName);

        Optional.ofNullable(request.getLastName())
                .ifPresent(user::setLastName);

        Optional.ofNullable(request.getEmail())
                .ifPresent(user::setEmail);

        Optional.ofNullable(request.getBio())
                .ifPresent(user::setBio);

        Optional.of(request.getAge())
                .ifPresent(user::setAge);

        userService.update(user);
    }
}
