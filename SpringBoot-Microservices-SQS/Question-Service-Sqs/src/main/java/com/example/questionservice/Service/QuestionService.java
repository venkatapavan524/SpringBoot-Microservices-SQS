package com.example.questionservice.Service;

import com.example.questionservice.DTO.QuestionDTO;
import com.example.questionservice.DTO.ResponseDTO;
import com.example.questionservice.Model.Question;
import com.example.questionservice.Repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;



    public ResponseEntity<List<Question>> getallquestions() {
        try {
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<Question>> getbycategory(String category) {
        try {
            return new ResponseEntity<>(questionRepo.findByCategory(category),HttpStatus.OK);
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> addquestion(Question question) {
        try {
            questionRepo.save(question);
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        }
        catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Bad Request", HttpStatus.BAD_REQUEST);
        }
    }


    public List<Question> getrandomquestion(String category, int noofquestions) {
        return questionRepo.findRandomQuestionsByCategory(category, noofquestions);
    }

    public List<Integer> generate(String category, int noofquestions) {

        return questionRepo.findQuestionIds(category,noofquestions);

    }

    public List<QuestionDTO> getquestions(List<Integer> ids) {

        List finalquestions = new ArrayList();

        for ( Integer questionid : ids) {
            Question question = questionRepo.findById(questionid).get();

            QuestionDTO questionDTO = new QuestionDTO();

            questionDTO.setId((question.getId()));
            questionDTO.setOption1(question.getOption1());
            questionDTO.setOption2(question.getOption2());
            questionDTO.setOption3(question.getOption3());
            questionDTO.setOption4(question.getOption4());
            questionDTO.setQuestionTitle(question.getQuestionTitle());

            finalquestions.add(questionDTO);
        }

        return finalquestions;
    }

    public ResponseEntity<Integer> result(List<ResponseDTO> responses) {

        int count =0;
        for(ResponseDTO response : responses){
            Question question = questionRepo.findById(response.getId()).get();
            if (response.getResponse().equals(question.getRightAnswer())){
                count++;
            }
        }
        return new ResponseEntity<>(count, HttpStatus.OK);
    }
}
