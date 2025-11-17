package com.example.api_timeline.services;


import com.example.api_timeline.entity.Post;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    public List<Post> getPagedPost(int page, int size){

    }

    public List<Post> getAllPosts(){

    }

    public List<Object> getAllComments(Long idPost){

    }

    public void likePost(Long idUser, Long idPost){

    }

    public void unlikePost(Long idUser, Long idPost){

    }

    public void addCommentToPost(Long idPost, Long idUser){

    }
}
