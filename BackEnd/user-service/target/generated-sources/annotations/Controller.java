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
public class Controller {
    private final UserFacade userFacade;

    @PostMapping("/create-user")
    public ResponseEntity<Void> create(@RequestBody UserCreateRequest request) {
        userFacade.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/get-all-users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userFacade.findAll());
    }

    @GetMapping("/get-user/{username}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String username) {
        return ResponseEntity.ok(userFacade.getUserByUsername(username));
    }

    @PutMapping("/update-user/{username}")
    public ResponseEntity<Void> update(@RequestBody UserUpdateRequest request, @PathVariable String username) {
        userFacade.update(request, username);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete-user/{username}")
    public ResponseEntity<Void> delete(@PathVariable String username) {
        userFacade.delete(username);
        return ResponseEntity.noContent().build();
    }
}
