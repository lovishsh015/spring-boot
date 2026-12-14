package com.venom.http_request_demo.controller;

import com.venom.http_request_demo.exception.ContentNotFoundException;
import com.venom.http_request_demo.model.Post;
import com.venom.http_request_demo.model.User;
import com.venom.http_request_demo.repository.PostRepository;
import com.venom.http_request_demo.repository.UserRepository;
import com.venom.http_request_demo.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public Post createPost(@RequestParam int userId, @RequestParam String title, @RequestParam String content){
        return postService.savePost(userId, title, content);
    }

    @GetMapping("/user/{userId}")
    public List<Post> getPosts(@PathVariable int userId){
        return postService.getUserPosts(userId);
    }
}
