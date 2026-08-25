package com.projetstage.event.Controller;

import com.projetstage.event.Model.Mail;
import com.projetstage.event.Services.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin("*")
@RestController
public class MailRestController {
    @Autowired
    private MailService mailService;
    @RequestMapping(value="/sendMail",method= RequestMethod.POST)
    public String sendMail(){
        System.out.println("Spring Mail - Sending Simple Email with JavaMailSender Example");
        Mail mail = new Mail();
        mail.setFrom("wassimbr01@gmail.com");
        mail.setTo("wassimbr01@gmail.com");
        mail.setSubject("Sending Simple Email with JavaMailSender Example");
        mail.setContent("This tutorial demonstrates how to send a simple email using Spring Framework.");
        mailService.sendSimpleMessage(mail);
        return "ok";
    }
}











