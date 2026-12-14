package com.venom.http_request_demo.service;

import com.venom.http_request_demo.exception.ContentNotFoundException;
import com.venom.http_request_demo.model.Post;
import com.venom.http_request_demo.model.Tag;
import com.venom.http_request_demo.repository.PostRepository;
import com.venom.http_request_demo.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class TagService {
    private final TagRepository tagRepository;
    private final PostRepository postRepository;

    public void addTagsToPost(int postId, List<String> tags){
        Post post = postRepository.findById(postId).orElseThrow(() ->
                new ContentNotFoundException("No post with Id: " + postId + " found"));

        for(String tagName: tags){
            Tag tag = tagRepository.findByName(tagName)
                    .orElseGet(() -> {
                        Tag newTag = new Tag();
                        newTag.setName(tagName);
                        return tagRepository.save(newTag);
                    });
            post.getTags().add(tag);
        }

        postRepository.save(post);
    }
}
