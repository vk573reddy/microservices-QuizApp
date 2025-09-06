package com.example.quiz.service.servicelayer;


import com.example.quiz.service.Feign.QuizInterface;
import com.example.quiz.service.model.Question;
import com.example.quiz.service.model.QuestionWrapper;
import com.example.quiz.service.model.Quiz;
import com.example.quiz.service.model.Response;
import com.example.quiz.service.repo.QuizDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class QuizService {

    @Autowired
    QuizDao quizdao;

    @Autowired
   QuizInterface quizInterface;




    public ResponseEntity<String> getQuiz(String category, int numQ, String title) {
        // Add validation
        if (numQ <= 0) {
            return new ResponseEntity<>("Number of questions must be greater than 0", HttpStatus.BAD_REQUEST);
        }

        try {
            ResponseEntity<List<Integer>> response = quizInterface.getQuestionsForQuiz(category, numQ);
            List<Integer> questions = response.getBody();

            // Check if questions were retrieved
            if (questions == null || questions.isEmpty()) {
                return new ResponseEntity<>("No questions found for category: " + category, HttpStatus.NOT_FOUND);
            }

            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestionIds(questions);
            quizdao.save(quiz);

            return new ResponseEntity<>("Successfully created", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error creating quiz", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    public ResponseEntity<List<QuestionWrapper>> getquizQuestions(Integer id) {

        Quiz quiz = quizdao.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsFromId(questionIds);
        return questions;

    }

    public ResponseEntity<Integer> CalculateResult(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score = quizInterface.getScore(responses);
        return score;
    }
}
