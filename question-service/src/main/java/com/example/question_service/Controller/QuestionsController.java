package com.example.question_service.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.question_service.Entity.QuestionWrapper;
import com.example.question_service.Entity.Questions;
import com.example.question_service.Entity.Response;
import com.example.question_service.Service.questionService;


@RestController
@RequestMapping("question")
public class QuestionsController {
	
	@Autowired
	questionService questionservice;
	
	@Autowired
	Environment environment;
	
	@GetMapping("/allQuestions")
	public ResponseEntity<List<Questions>> getallQuestions()
	{
		return questionservice.getAllQuestions();
	}
	
	@GetMapping("/category/{category}")
	public ResponseEntity<List<Questions>> getQuestionsByCategory(@PathVariable String category)
	{
		return questionservice.findByCategory(category);
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addQuestion(@RequestBody Questions question)
	{
		return questionservice.addquestion(question);
	}
	
	//generate quiz
	
	@GetMapping("generate")
	public ResponseEntity<List<Integer>> createQuiz(@RequestParam String categoryName, @RequestParam int numQuestions)
	{
		return questionservice.getQuestionsForQuiz(categoryName, numQuestions);
	}
	
	//getQuestions
	
	@PostMapping("getQuestions")
	public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds)
	{
		System.out.println(environment.getProperty("local.server.port"));		
		return questionservice.getQuestionsFromId(questionIds);
		
	}
	
	//calculate result
	
	@PostMapping("submitquiz/{id}")
	public ResponseEntity<Integer> submitQuiz(@PathVariable int id,@RequestBody List<Response> responses)
	{
		return questionservice.calculateResult(responses);
	}
}
