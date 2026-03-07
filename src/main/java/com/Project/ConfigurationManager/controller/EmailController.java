package com.Project.ConfigurationManager.controller;

import com.Project.ConfigurationManager.service.CounterService;
import com.Project.ConfigurationManager.service.EmailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {

    private final CounterService countInit;
    private final EmailService obj;

    public EmailController(EmailService obj , CounterService countInit ){
        this.obj =obj;
        this.countInit = countInit;
    }


    @GetMapping("/email")
    public String sendEmail(@RequestParam("to") String to,@RequestParam("from") String from,@RequestParam("body") String body ){
        countInit.incerement();
        System.out.println(countInit.getCount() +"currecnt cpunt ");
      return obj.sendMail(to,from,body);

    }

}
