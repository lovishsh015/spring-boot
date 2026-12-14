package com.venom.http_request_demo.service;

import com.venom.http_request_demo.exception.ContentNotFoundException;
import com.venom.http_request_demo.model.Post;
import com.venom.http_request_demo.model.User;
import com.venom.http_request_demo.repository.PostRepository;
import com.venom.http_request_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public Post savePost(int userId, String title, String content){
        User user = userRepository.findById(userId).orElseThrow(() -> new ContentNotFoundException("User with ID: " + userId + " not found"));

        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setUser(user);
        return postRepository.save(post);
    }

    public List<Post> getUserPosts(int id){
        return postRepository.findByUserId(id);
    }
}
