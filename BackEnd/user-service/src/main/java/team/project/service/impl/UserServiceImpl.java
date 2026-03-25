package team.project.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import team.project.dto.request.UserRequest;
import team.project.dto.request.UserUpdateRequest;
import team.project.dto.response.UserResponse;
import team.project.entity.User;
import team.project.repository.UserRepository;
import team.project.service.UserService;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void create(UserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        userRepository.save(user);
    }

    @Override
    public void delete(String username) {
        User user = userRepository.getUserByUsername(username).orElseThrow();
        userRepository.delete(user);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public UserResponse getUser(String username) {
        User user = userRepository.getUserByUsername(username).orElseThrow();
        return new UserResponse(user);
    }

    @Override
    public void update(UserUpdateRequest request, String username) {
        User user = userRepository.getUserByUsername(username).orElseThrow();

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

        userRepository.save(user);
    }
}