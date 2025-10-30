package com.vicky.quiz_service.Controller;

import com.vicky.quiz_service.Model.QuestionWrapper;
import com.vicky.quiz_service.Model.QuizDto;
import com.vicky.quiz_service.Model.Response;
import com.vicky.quiz_service.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto){
        return quizService.createQuiz(quizDto.getCategoryName(), quizDto.getNumQuestions(), quizDto.getTitle());
        //http://localhost:8090/quiz/create - Sample URL to create a quiz
        //Sample JSON Body:
        /*
        {
            "categoryName": "Java",
            "numQuestions": 5,
            "title": "Java Basics Quiz"
        }
         */
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(@PathVariable Integer id) {
        return quizService.getQuizQuestion(id);
        //http://localhost:8090/quiz/get/1 - Sample URL to get quiz questions
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id , @RequestBody List<Response> responses) {
        return quizService.calculateResult(id, responses);
        //http://localhost:8090/quiz/submit/1 - Sample URL to submit quiz and get score
        //Sample JSON Body:
        /*
        [
            {
                "questionId": 1,
                "givenAnswer": "A"
            },
            {
                "questionId": 2,
                "givenAnswer": "B"
            }
         */
    }
}
