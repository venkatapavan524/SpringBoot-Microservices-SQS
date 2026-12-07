package com.example.questionservice.Controller;


import com.example.questionservice.DTO.QuestionDTO;
import com.example.questionservice.DTO.ResponseDTO;
import com.example.questionservice.Model.Question;
import com.example.questionservice.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allquestions")
    public ResponseEntity<List<Question>> getallquestions(){
        return questionService.getallquestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getbycategory(@PathVariable String category){
        return questionService.getbycategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addquestion(@RequestBody Question question){
        return questionService.addquestion(question);
    }

    @GetMapping("getrandomquestions")
    public List<Question> getquestions(@RequestParam String category, @RequestParam int noofquestions)
    {
        return questionService.getrandomquestion(category, noofquestions);
    }

    @GetMapping("generate")
    public List<Integer> generate(@RequestParam String category, @RequestParam int noofquestions){
        return questionService.generate(category,noofquestions);
    }

    @PostMapping("getquestions")
    public List<QuestionDTO> getquestions(@RequestBody List<Integer> ids){
        return questionService.getquestions(ids);
    }

    @PostMapping("result")
    public ResponseEntity<Integer> result(@RequestBody List<ResponseDTO> responses){
        return questionService.result(responses);

    }
}
