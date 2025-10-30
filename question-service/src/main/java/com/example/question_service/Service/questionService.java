package com.example.question_service.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.question_service.Entity.QuestionWrapper;
import com.example.question_service.Entity.Questions;
import com.example.question_service.Entity.Response;
import com.example.question_service.Repository.questionDao;

@Service
public class questionService {

	@Autowired
	questionDao questiondao;
	
	
	public ResponseEntity<List<Questions>> getAllQuestions() {
		try {
		return new ResponseEntity<>(questiondao.findAll(), HttpStatus.OK);
		} 
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList(), HttpStatus.BAD_REQUEST);
	}


	public ResponseEntity<List<Questions>> findByCategory(String category) {
		try {
		return new ResponseEntity<>(questiondao.getByCategory(category), HttpStatus.OK);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList(), HttpStatus.BAD_REQUEST);
	}


	public ResponseEntity<String> addquestion(Questions question) {
	
		questiondao.save(question);
		return new ResponseEntity<>("Success", HttpStatus.CREATED);
		
	}


	public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, int numQuestions) {
		List<Integer> questions = questiondao.findRandomQuestionsByCategory(categoryName, numQuestions);
		
		return new ResponseEntity<>(questions, HttpStatus.OK);
	}


	public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
		
		List<QuestionWrapper> wrappers = new ArrayList<>();
		List<Questions> questions = new ArrayList<>();
		
		for(int question: questionIds)
		{
			questions.add(questiondao.findById(question).get());
		}
		
		for(Questions questionsdb: questions)
		{
			QuestionWrapper qw = new QuestionWrapper();
			qw.setId(questionsdb.getId());
			qw.setQuestion(questionsdb.getQuestion());
			qw.setOption1(questionsdb.getOption1());
			qw.setOption2(questionsdb.getOption2());
			qw.setOption3(questionsdb.getOption3());
			qw.setOption4(questionsdb.getOption4());
			
			wrappers.add(qw);
		}
		
		
		return new ResponseEntity<>(wrappers, HttpStatus.OK);
	}


	public ResponseEntity<Integer> calculateResult(List<Response> responses) {
		// TODO Auto-generated method stub
		int right = 0;
		
		for(Response response: responses)
		{
			Questions question = questiondao.findById(response.getId()).get();
			
			if(response.getResponse().equals(question.getCorrectOption()));
		}
		
		return new ResponseEntity<>(right, HttpStatus.OK);
		
	}

}
