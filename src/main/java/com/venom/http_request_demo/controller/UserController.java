package com.venom.http_request_demo.controller;

import com.venom.http_request_demo.dto.UserRequest;
import com.venom.http_request_demo.dto.UserResponse;
import com.venom.http_request_demo.model.User;
import com.venom.http_request_demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    @Operation(summary = "Gets all users", description = "Gets all users from the system")
    public List<UserResponse> getUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable int id){
        return userService.getUserById(id);
    }

    @PostMapping
    public UserResponse createUser(@RequestBody @Valid UserRequest request){
        return userService.createUser(request);
    }

    @PutMapping
    public UserResponse replaceUser(@RequestParam int id, @RequestBody @Valid UserRequest request){
        return userService.replaceUser(id, request);
    }

    @PatchMapping
    public UserResponse updateUser(@RequestParam int id, @RequestBody @Valid UserRequest request){
        return userService.updateUser(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<User> findByName(@RequestParam String name){
        return userService.searchUsersByName(name);
    }
}
