package com.login.api_login.Services;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.login.api_login.DTOs.EmailDTO;
import com.login.api_login.Rabbitqm.RabbitQMConfig;

@Service
public class EmailProducer {
    

    @Autowired
    private RabbitTemplate rabbitTemplate;


    public void enviarEmail(EmailDTO emailDTO){
        rabbitTemplate.convertAndSend(RabbitQMConfig.FILA_EMAIL, emailDTO);
    }


    public void enviarEmail(String para, String assunto, String mensagem) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'enviarEmail'");
    }
}
