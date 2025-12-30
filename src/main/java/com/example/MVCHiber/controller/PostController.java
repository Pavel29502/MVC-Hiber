package com.example.MVCHiber.controller;

import com.example.MVCHiber.model.Post;
import com.example.MVCHiber.service.PostService;
import com.example.MVCHiber.service.WriterService;

public class PostController {
    private final PostService postService;
    private final WriterService writerService;

    public PostController(PostService postService, WriterService writerService) {
        this.postService = postService;
        this.writerService = writerService;
    }

    public void createPost() {
        Post post = postService.createPost("Новый пост про Java и Hibernate!", 1L, null);
        System.out.println(post.getContent() + " создан");
    }

    public void getPost() {
        Post post = postService.getPostById(1L);
        if (post != null) {
            System.out.println(post.getContent() + " найден");
        }
    }

    public void updatePost() {
        postService.updatePost(1L, "Обновлённый пост про Spring!");
        System.out.println("Post обновлен");
    }

    public void deletePost() {
        postService.deletePost(1L);
        System.out.println("Post удален");
    }
}
