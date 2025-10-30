package com.vicky.question_service.Controller;


import com.vicky.question_service.Model.Question;
import com.vicky.question_service.Model.QuestionWrapper;
import com.vicky.question_service.Model.Response;
import com.vicky.question_service.Service.QuestionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;

    @Autowired
    Environment environment;



    @GetMapping("allquestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return questionService.getAllQuestions();
        //http://localhost:8080/question/allquestions - Sample URL to get all questions
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category){
        return questionService.getQuestionsByCategory(category);
        //http://localhost:8080/question/category/Java - Sample URL to get questions by category
    }

    @PostMapping("add")
    public  ResponseEntity<String> addQuestion(@RequestBody Question question){
        return  questionService.addQuestion(question);
        //http://localhost:8080/question/add - Sample URL to add a question
        //Sample JSON Body:
        /*
        {
            "questionTitle": "What is Java?",
            "optionA": "A programming language",
            "optionB": "A coffee brand",
            "optionC": "An island",
            "optionD": "All of the above",
            "correctAnswer": "D",
            "category": "Java"
         */
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName, @RequestParam Integer numQuestions ){
        return questionService.getQuestionsForQuiz(categoryName, numQuestions);
        //http://localhost:8080/question/generate?categoryName=Java&numQuestions=5 - Sample URL to generate questions for a quiz
        // This will return a list of question IDs
        // Use these IDs to fetch the actual questions using the getQuestionsFromId endpoint
        // Sample URL to fetch questions using IDs:
        // http://localhost:8080/question/getQuestions
        // Sample JSON Body:
        /*
        [1,2,3,4,5]
         */
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds){
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromId(questionIds);
        //http://localhost:8080/question/getQuestions - Sample URL to get questions from IDs
        // Sample JSON Body:
        /*
        [1,2,3,4,5]
         */
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses)
    {
        return questionService.getScore(responses);
        //http://localhost:8080/question/getScore - Sample URL to get score
        // Sample JSON Body:
        /*
        [
            {
                "questionId": 1,
                "givenAnswer": "true"
            },
            {
                "questionId": 2,
                "givenAnswer": "environment friendly"   //give complete answer text for MCQs
            }
         */
    }


}
