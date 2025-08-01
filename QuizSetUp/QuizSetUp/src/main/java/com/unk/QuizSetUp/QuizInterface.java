package com.unk.QuizSetUp;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QustionSetUp")

public interface QuizInterface {
    @GetMapping("fetchQuestion")
    public List<Integer> fetchQuestion(@RequestParam("numQ") int numq, @RequestParam("cat") String cat);

    @GetMapping("getOneFullQuestion")
    public Question getFullQuestion(@RequestParam int qid);


    @GetMapping("calculated")
    public int genuineCalculateScore(@RequestParam("questionId")int Qid,@RequestParam("CORRECTanswer")String answer);



}
