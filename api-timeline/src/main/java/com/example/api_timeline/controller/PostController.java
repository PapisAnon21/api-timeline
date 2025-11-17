package com.example.api_timeline.controller;


import com.example.api_timeline.entity.Post;
import com.example.api_timeline.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/posts")
@RequiredArgsConstructor
public class PostController {

    final PostService postService;

    @GetMapping(value = "/all")
    @ResponseStatus(HttpStatus.OK)
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }


    @GetMapping("/paged")
    public ResponseEntity<List<Post>> getPagedEleves(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        List<Post> postList = postService.getPagedPost(page, size);
        return new ResponseEntity<>(postList, HttpStatus.OK);
    }

    @GetMapping("/{idPost}/all-commentaires")
    @ResponseStatus(HttpStatus.OK)
    public List<Object> getAllCommentaires(@PathVariable Long idPost) {
        return postService.getAllComments(idPost);
    }

    @PostMapping("/{idPost}/{idUser}/like")
    @ResponseStatus(HttpStatus.OK)
    public void likePost(@PathVariable Long idPost, @PathVariable Long idUser ) {
        postService.likePost(idPost, idUser);
    }


    @PostMapping("/{idPost}/{idUser}/unlike")
    @ResponseStatus(HttpStatus.OK)
    public List<Post> getAllCommentaires(@PathVariable Long idPost, @PathVariable Long idUser) {
        postService.unlikePost(idPost, idUser);
    }

    @PostMapping("/{idPost}/{idUser}/comment")
    @ResponseStatus(HttpStatus.OK)
    public List<Post> addCommentToPost(@PathVariable Long idPost, @PathVariable Long idUser) {
        postService.addCommentToPost(idPost, idUser);
    }



}
