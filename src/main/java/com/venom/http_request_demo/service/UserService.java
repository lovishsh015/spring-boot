package com.venom.http_request_demo.service;

import com.venom.http_request_demo.dto.UserRequest;
import com.venom.http_request_demo.dto.UserResponse;
import com.venom.http_request_demo.exception.ContentNotFoundException;
import com.venom.http_request_demo.mapper.UserMapper;
import com.venom.http_request_demo.model.User;
import com.venom.http_request_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserMapper mapper;
    private final UserRepository userRepository;

    public List<UserResponse> getAllUsers(){
        log.info("Fetching all users");
        List<UserResponse> usersList = new ArrayList<>();
        for(User user: userRepository.findAll()){
            usersList.add(mapper.toResponse(user));
        }
        return usersList;
    }

    public UserResponse getUserById(int id){
        User user = userRepository.findById(id).orElse(null);
        if(user == null){
            throw new ContentNotFoundException("User for ID: " + id + " not found");
        }
        return mapper.toResponse(user);
    }

    public UserResponse createUser(UserRequest request){
        User user = userRepository.save(mapper.toUser(request));

        return mapper.toResponse(user);
    }

    public UserResponse replaceUser(int id, UserRequest request){
        User user = mapper.toUser(request);
        user.setId(id);
        userRepository.save(user);
        return mapper.toResponse(user);
    }

    public UserResponse updateUser(int id, UserRequest request){
        User existingUser = userRepository.findById(id).orElse(null);
        if(existingUser == null){
            throw new ContentNotFoundException("User for ID: " + id + " not found");
        }
        User newUser = mapper.toUser(request);
        if(newUser.getAge() > 0){
            existingUser.setAge(newUser.getAge());
        }
        if(newUser.getName() != null && !newUser.getName().isBlank()){
            existingUser.setName(newUser.getName());
        }
        userRepository.save(existingUser);
        return mapper.toResponse(existingUser);
    }

    public void deleteUser(int id){
        userRepository.deleteById(id);
    }

    public List<User> searchUsersByName(String name){
        return userRepository.findByNameContainingIgnoreCase(name);
    }
}
