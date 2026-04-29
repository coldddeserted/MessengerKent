package team.project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import team.project.dto.request.UserCreateRequest;
import team.project.dto.request.UserUpdateRequest;
import team.project.dto.response.UserResponse;
import team.project.entity.User;
import team.project.facade.UserFacade;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserFacade userFacade;

    @PostMapping("/user-create")
    public ResponseEntity<Void> create(@RequestBody UserCreateRequest request) {
        userFacade.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @PostMapping("/user-delete")
    public ResponseEntity<Void> delete(@RequestBody String username) {
        userFacade.delete(username);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping("/show-all-users")
    public ResponseEntity<List<User>> findAll() {
        return ResponseEntity.ok(userFacade.findAll());
    }
    @GetMapping("/show-user")
    public ResponseEntity<UserResponse>  getUserByUsername(@RequestParam String username) {
        UserResponse response = userFacade.getUserByUsername(username);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/user-update")
    public ResponseEntity<Void> update(@RequestBody UserUpdateRequest request, @RequestParam String username) {
        userFacade.update(request, username);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
