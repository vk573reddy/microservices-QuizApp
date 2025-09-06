package com.example.quiz.service.model;

import lombok.Data;
import org.springframework.web.bind.annotation.RequestParam;

@Data
public class QuizDto {

    private String category;
    private  int numQ;
    private String title;
}
