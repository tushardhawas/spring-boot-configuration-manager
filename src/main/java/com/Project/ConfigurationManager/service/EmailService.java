package com.Project.ConfigurationManager.service;


import com.Project.ConfigurationManager.model.EmailRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "feature.email",value = "enable",havingValue="true" ,matchIfMissing = false)
public class EmailService  {

    public String sendMail(String to,String from,String body){
        System.out.println("Email send to"+to);
        System.out.println("Email send to"+body);
        return "Successfully Email send";
    }
    public String sendMailthroughobj(EmailRequest obj){
        System.out.println("Email send to"+obj.getTo());
        System.out.println("Email send to"+obj.getBody());
        return "Successfully Email send";
    }



}
