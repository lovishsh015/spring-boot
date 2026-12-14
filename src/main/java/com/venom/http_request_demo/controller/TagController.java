package com.venom.http_request_demo.controller;

import com.venom.http_request_demo.exception.ContentNotFoundException;
import com.venom.http_request_demo.model.Post;
import com.venom.http_request_demo.model.Tag;
import com.venom.http_request_demo.repository.PostRepository;
import com.venom.http_request_demo.repository.TagRepository;
import com.venom.http_request_demo.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @PostMapping("/{postId}")
    public void addTagsToPost(@PathVariable int postId, @RequestBody List<String> tags){
        tagService.addTagsToPost(postId, tags);
    }
}
