package com.example.quiz.service.controller;


import com.example.quiz.service.model.QuestionWrapper;
import com.example.quiz.service.model.QuizDto;
import com.example.quiz.service.model.Response;
import com.example.quiz.service.servicelayer.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService quizservice;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto){
        return quizservice.getQuiz(quizDto.getCategory(),quizDto.getNumQ(),quizDto.getTitle());
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getquizQuestions(@PathVariable Integer id){
        return quizservice.getquizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id , @RequestBody List<Response> responses){
        return quizservice.CalculateResult(id,responses);
    }
}
