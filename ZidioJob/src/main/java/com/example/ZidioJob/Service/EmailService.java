package com.example.ZidioJob.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.example.ZidioJob.DTO.EmailRequest;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public String sendEmail(EmailRequest request) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(request.getTo());
            helper.setSubject(request.getSubject());
            helper.setText(request.getMessage(), false); // true for HTML
            helper.setFrom("no-reply@zidiojob.com");

            mailSender.send(message);
            return "Email sent successfully";

        } catch (MessagingException e) {
            e.printStackTrace();
            return "Failed to send email: " + e.getMessage();
        }
    }
}




//package com.example.ZidioJob.Service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//import com.example.ZidioJob.DTO.EmailRequest;
//
//@Service
//public class EmailService {
//
//    @Autowired
//    private JavaMailSender mailSender;
//
//    public String sendEmail(EmailRequest request) {
//        trt{SimpleMailMessage message = new SimpleMailMessage();
//
//        message.setTo(request.getTo());
//        message.setSubject(request.getSubject());
//        message.setText(request.getMessage());
//        message.setFrom("no-reply@zidiojob.com");
//
//        mailSender.send(message);
//        return "Email sent successfully";
//    } catch(Exception e)e.printStackTrace();
//return "Failed to send email: " + e.getMessage();
//}

//}
