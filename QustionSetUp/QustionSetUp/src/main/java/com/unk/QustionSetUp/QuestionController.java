package com.unk.QustionSetUp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController


public class QuestionController {
    @Autowired
    QuestionService Service;
    @RequestMapping("/")
    public String homePage(){
        return "Home Page";
    }
    @PostMapping("/addQuestion")
    public String addingQuestion(@RequestBody List<Question> q){
String ss=Service.addQuestions(q);

        return ss;
    }

    @GetMapping("/showQuestions")
    public List<Question> showQuestions(){
        List<Question> Questions=Service.fetchingQuestions();
        return Questions;
    }

    @GetMapping("fetchQuestion")
    public List<Integer> fetchQuestion(@RequestParam("numQ") int numq,@RequestParam("cat") String cat){
        List<Integer> qnos=Service.getting(numq,cat);
        return qnos;
    }

    @GetMapping("getOneFullQuestion")
    public Question getFullQuestion(@RequestParam int qid){
        Question qqq=Service.getQuestionFull(qid);
        return qqq;
    }

    @GetMapping("calculated")
    public int genuineCalculateScore(@RequestParam("questionId")int Qid,@RequestParam("CORRECTanswer")String answer){
       int a= Service.calculation(Qid,answer);
        return a;

    }
    

}
