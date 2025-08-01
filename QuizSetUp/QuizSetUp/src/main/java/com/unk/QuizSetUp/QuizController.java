package com.unk.QuizSetUp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("Quiz")
public class QuizController {
    @Autowired
    QuizService service;
    @Autowired
    studentInterface inter;
    @RequestMapping("/")
    public String home(){
        return "home quiz";
    }
//    @GetMapping("/generateQuestion")
//    public String generateQuestion(@RequestParam("num") int numQ,@RequestParam("cat") String cat,@RequestParam("title") String title){
//String ss=service.generateQuestion(numQ,cat,title);
//        return ss;
//    }

    @GetMapping("/urGenerateQuestion")
    public String urGenerate(@RequestParam("s_id")int s_id,@RequestParam("title") String title){

   String s=service.getStudent(s_id,title);
   String concat="Hey"+s+ "Your's Question Genertaion Is Done";
        return concat;
    }

    @GetMapping("showQuestion/{sid}")
    public List<QuestionWrapper> showDesiredQuestion(@PathVariable("sid") int id){

       List<QuestionWrapper> Qwrapper= service.showGeneratedQuestion(id);

        return Qwrapper;

    }

    @GetMapping("submitQuiz")
    public String submitQuiz(@RequestBody List<ResponseQuiz> resQuiz){
        String ss=service.submitQuiz(resQuiz);

                return ss;
    }

    @GetMapping("calculateScore")
    public String calcScore(@RequestParam("aid") int sid){

    String ready=service.calculateScore(sid);

        return ready;
    }



    @GetMapping("showResult/{st_Id}")
    public String showingResult(@PathVariable("st_Id") int idNo){
        String TestResult=service.fetchResult(idNo);

        return TestResult;
    }

}
