package team.project.facade;

import team.project.dto.request.UserCreateRequest;
import team.project.dto.request.UserUpdateRequest;
import team.project.dto.response.UserResponse;
import team.project.entity.User;

import java.util.List;

public interface UserFacade {
    void create(UserCreateRequest request);
    void delete(String username);
    List<User> findAll();
    UserResponse getUserByUsername(String username);
    void update(UserUpdateRequest request, String username);
}
