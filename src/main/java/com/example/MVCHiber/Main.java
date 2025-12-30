package com.example.MVCHiber;

import com.example.MVCHiber.Repository.LabelRepository;
import com.example.MVCHiber.Repository.PostRepository;
import com.example.MVCHiber.Repository.WriterRepository;
import com.example.MVCHiber.controller.LabelController;
import com.example.MVCHiber.controller.PostController;
import com.example.MVCHiber.controller.WriterController;
import com.example.MVCHiber.service.LabelService;
import com.example.MVCHiber.service.PostService;
import com.example.MVCHiber.service.WriterService;

public class Main {
    public static void main(String[] args) {

        WriterRepository writerRepository = new WriterRepository();
        WriterService writerService = new WriterService(writerRepository);
        WriterController writerController = new WriterController(writerService);
        writerController.createWriter();
        writerController.getWriter();
//        writerController.updateWriter();
//        writerController.deleteWriter();

        LabelRepository labelRepository = new LabelRepository();
        LabelService labelService = new LabelService(labelRepository);
        LabelController labelController = new LabelController(labelService);
        labelController.createLabel();
//        labelController.getLabel();
//        labelController.updateLabel();
//        labelController.deleteLabel();

        PostRepository postRepository = new PostRepository();
        PostService postService = new PostService(postRepository, writerService, labelService);
        PostController postController = new PostController(postService, writerService);
        postController.createPost();
//        postController.getPost();
//        postController.updatePost();
//        postController.deletePost();
    }
}
