package com.unk.QustionSetUp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class QuestionService {
    @Autowired
QuestionRepo Dao;
    public String addQuestions(List<Question> questions) {

        Dao.saveAll(questions);
        return "Saving Done";
    }

    public List<Question> fetchingQuestions() {
       List<Question> questions= Dao.findAll();
       return questions;
    }

    public List<Integer> getting(int numq, String cat) {
        List<Integer> qnos=Dao.findQuestions(cat,numq);
        return qnos;
    }

    public Question getQuestionFull(int qid) {
        Question qq=Dao.getFullQuestion(qid);
        return qq;
    }

    public int calculation(int qid, String answer) {
        int count=00000;
        String actualAnswer=Dao.findAnswer(qid);
       if(actualAnswer.equals(answer)){
           count =1;
       }
       else {
           count=0;
       }
        return count;
    }
}
