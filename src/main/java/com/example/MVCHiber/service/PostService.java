package com.example.MVCHiber.service;

import com.example.MVCHiber.Repository.PostRepository;
import com.example.MVCHiber.model.Post;
import com.example.MVCHiber.model.Writer;
import java.time.LocalDateTime;
import java.util.List;

public class PostService {
    private final PostRepository postRepository;
    private final WriterService writerService;
    private final LabelService labelService;

    public PostService(PostRepository postRepository,
                       WriterService writerService,
                       LabelService labelService) {
        this.postRepository = postRepository;
        this.writerService = writerService;
        this.labelService = labelService;
    }

    public Post createPost(String content, Long writerId, List<Long> labelList) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Content не должен быть пустым");
        }

        Writer writer = writerService.getWriterById(writerId);
        if (writer == null) {
            throw new IllegalArgumentException(writerId + " Writer не найден");
        }

        Post post = new Post(content.trim(), writer);
        postRepository.save(post);
        System.out.println("Post создан");
        return post;
    }


    public Post getPostById(Long id) {
        Post post = postRepository.findById(id);
        if (post == null) {
            System.out.println("Post не найден " + post);
        } else {
            System.out.println("Post найден");
        }
        return post;
    }

    public List<Post> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        System.out.println("Всего постов: " + posts.size());
        return posts;
    }

    public Post updatePost(Long id, String newContent) {
        Post post = postRepository.findById(id);
        if (post != null) {
            post.setContent(newContent.trim());
            post.setUpdated(LocalDateTime.now());
            postRepository.update(post);
            System.out.println(id + " Post обновлен");
        } else {
            System.out.println(id + " Post не найден");
        }
        return post;
    }

    public void deletePost(Long id) {
        Post post = postRepository.findById(id);
        if (post != null) {
            postRepository.delete(id);
            System.out.println(id + " Post удален");
        } else {
            System.out.println(id + " Post с таким id не найден");
        }
    }
}
