package team.project.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import team.project.entity.User;
import team.project.repository.UserRepository;
import team.project.service.UserService;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


    @Override
    public void create(User user) {
        userRepository.save(user);
    }

    @Override
    public void delete(User user) {
        userRepository.delete(user);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User getUserByUsername(String username) {
        return userRepository.getUserByUsername(username).orElseThrow();
    }

    @Override
    public void update(User user) {
        userRepository.save(user);
    }
}