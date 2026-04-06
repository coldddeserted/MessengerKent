package team.project.service;


import team.project.entity.User;

import java.util.List;

public interface UserService {
    void create(User user);
    void delete(User user);
    List<User> findAll();
    User getUserByUsername(String username);
    void update(User user);
}
