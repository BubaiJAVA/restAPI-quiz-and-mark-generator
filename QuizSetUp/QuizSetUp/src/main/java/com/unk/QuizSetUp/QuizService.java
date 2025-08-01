package com.unk.QuizSetUp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class QuizService {
    @Autowired
    QuizDao dao;
    @Autowired
QuizInterface interf;
    @Autowired
    responseQuizQuestion repoQuiz;
    @Autowired
    studentInterface iii;
@Autowired
    StoreInterface storing;
    public String generateQuestion(int numQ, String cat,String title,int sid,String name) {
        packet pack=new packet();
        pack.setNumq(numQ);
        pack.setCat(cat);
List<Integer> qns=interf.fetchQuestion(numQ,cat);
Quiz qq=new Quiz();
qq.setQuestionId(qns);
qq.setTitle(title);
qq.setCat(cat);
qq.setStudent_id(sid);
dao.save(qq);
        return name;
    }

    public String getStudent(int sId,String title) {
        String s="QUIZ SERVICE";
StudentRegistration sreg=iii.getDetails(sId);


if(sreg==null){
    s="FIRST U HAVE TO REGISTRATION";
}
else {


    String cat = sreg.getCategory();
    int s_id = sreg.getStudent_id();
    String name = sreg.getStudentName();
    s = generateQuestion(5, cat, title, s_id, name);
}
return s;
    }

    public List<QuestionWrapper> showGeneratedQuestion(int id) {
       Quiz quiz= dao.getQuizData(id);
      List<Integer> ids= quiz.getQuestionId();
List<QuestionWrapper> wrap=new ArrayList<>();
        for(Integer idt : ids) {
           Question q=interf.getFullQuestion(idt);
           QuestionWrapper out=new QuestionWrapper();
           out.setQuestion(q.getQuestion());
           out.setOption1(q.getOption1());
           out.setOption2(q.getOption2());
           out.setOption3(q.getOption3());
           out.setOption4(q.getOption4());
           out.setQ_id(q.getQ_id());
           out.setS_id(id);
           wrap.add(out);
        }
        return wrap;
    }

    public String submitQuiz(List<ResponseQuiz> resQuiz) {
        List<ResponseQuizSave> Qsave=new ArrayList<>();
        for(ResponseQuiz q:resQuiz){
            ResponseQuizSave ss=new ResponseQuizSave();
            ss.setAnswer(q.getAnswer());
            ss.setQ_id(q.getQ_id());
            ss.setS_id(q.getS_id());
            Qsave.add(ss);
        }
repoQuiz.saveAll(Qsave);
        return "SUCCESS SUBMISSION";
    }

    public String calculateScore(int sid) {
        List<ResponseQuizSave> RQS = repoQuiz.getAttemptAnswers(sid);
        int result = 0;
        String score_ready = "";
        if (RQS == null) {
            score_ready = "OOPS! NO RECORDS FOUND ";
        } else {


        for (ResponseQuizSave rsave : RQS) {
            int questionId = rsave.getQ_id();
            rsave.getS_id();
            String CORRECTanswer = rsave.getAnswer();
            int corrected = interf.genuineCalculateScore(questionId, CORRECTanswer);
            result = result + corrected;
        }

        StoreResult rsg = new StoreResult();
        rsg.setS_id(sid);
        rsg.setScore(result);
        storing.save(rsg);
            score_ready="SCORE IS READY FOR U";
    }
        return score_ready;
    }


    public String fetchResult(int idNo) {
String ff="";
        StoreResult resultAll=storing.fetchingResultRecord(idNo);
        if(resultAll==null){
            ff="OOPS! YOUR RECORD IS NOT FOUND";
        }
        else {
            int score = resultAll.getScore();
            int variable = resultAll.getS_id();
            String StudentName = iii.getStudName(variable);
            ff = "Hey " + StudentName + " " + " Your Result is Ready Now.. " + "Your Obtaining Marks is -> " + score + " Out Of 5";
            System.out.println(ff);
            return ff;
        }
        return ff;
    }
}
