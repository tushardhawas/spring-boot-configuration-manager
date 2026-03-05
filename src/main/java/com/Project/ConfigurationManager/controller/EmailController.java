package com.Project.ConfigurationManager.controller;

import com.Project.ConfigurationManager.service.EmailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {


    private final EmailService obj;

    public EmailController(EmailService obj){
        this.obj =obj;
    }


    @GetMapping("/email")
    public String sendEmail(@RequestParam("to") String to,@RequestParam("from") String from,@RequestParam("body") String body ){
      return obj.sendMail(to,from,body);
    }

}
