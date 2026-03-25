package team.project.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import team.project.dto.request.UserRequest;
import team.project.dto.request.UserUpdateRequest;
import team.project.dto.response.UserResponse;
import team.project.entity.User;
import team.project.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class Controller {
    private final UserService userService;

    @PostMapping("/create-user")
    public ResponseEntity<Void> create(@RequestBody UserRequest request) {
        userService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/get-all-users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/get-user/{username}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String username) {
        return ResponseEntity.ok(userService.getUser(username));
    }

    @PutMapping("/update-user/{username}")
    public ResponseEntity<Void> update(@RequestBody UserUpdateRequest request, @PathVariable String username) {
        userService.update(request, username);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete-user/{username}")
    public ResponseEntity<Void> delete(@PathVariable String username) {
        userService.delete(username);
        return ResponseEntity.noContent().build();
    }
}
