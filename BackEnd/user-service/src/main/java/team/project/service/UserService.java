package team.project.service;


import team.project.dto.request.UserRequest;
import team.project.dto.request.UserUpdateRequest;
import team.project.dto.response.UserResponse;
import team.project.entity.User;

import java.util.List;

public interface UserService {
    void create(UserRequest request);
    void delete(String username);
    List<User> findAll();
    UserResponse getUser(String username);
    void update(UserUpdateRequest request, String username);
}
