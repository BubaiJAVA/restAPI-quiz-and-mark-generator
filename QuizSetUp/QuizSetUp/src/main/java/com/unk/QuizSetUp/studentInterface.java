package com.unk.QuizSetUp;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("Register")
public interface studentInterface {

    @GetMapping("studentDetails")
    public StudentRegistration getDetails(@RequestParam("sId") int s_id);

    @GetMapping("getStudentName")
    public String getStudName(@RequestParam("variable") int sid);


}
