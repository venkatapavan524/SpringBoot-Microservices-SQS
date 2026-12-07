package com.example.questionservice.DTO;

import com.example.questionservice.Model.Question;
import lombok.Data;

import java.util.List;

@Data
public class CommonDTO {
    String title;
    String category;
    int noofquestions;

    String operation;

    List<Integer> questionids;

    List<QuestionDTO> questions;

    Integer quizid;
}
