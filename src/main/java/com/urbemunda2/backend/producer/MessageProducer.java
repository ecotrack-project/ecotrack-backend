package com.urbemunda2.backend.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.urbemunda2.backend.to.MailTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    @Autowired
    private JmsTemplate jmsTemplate;

    public void sendMessage(MailTO mailTO) throws JsonProcessingException {

        String jsonMessage = new ObjectMapper().writeValueAsString(mailTO);
        System.out.println("Sending message: " + jsonMessage);

        jmsTemplate.convertAndSend("mailerQueue", jsonMessage);

    }

}
