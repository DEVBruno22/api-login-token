package com.login.api_login.Services;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.login.api_login.DTOs.EmailDTO;

@Component
public class EmailConsumer {
    
    @Autowired
    private JavaMailSender mailSender;


    @RabbitListener(queues = "fila-email")
    public void processarEmail(EmailDTO emailDTO){
      SimpleMailMessage message = new SimpleMailMessage();

      message.setTo(emailDTO.para());
      message.setSubject(emailDTO.assunto());
      message.setText(emailDTO.mensagem());

      mailSender.send(message);

      System.out.println("Email enviado com sucesso!");
        
    }
}
