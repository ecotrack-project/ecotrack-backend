package com.ecotrack.backend.producer;

import com.ecotrack.backend.to.MailTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    @Autowired
    private JmsTemplate jmsTemplate;

    /**
     * Send message to mailerQueue
     * @param mailTO MailTO
     * @throws JsonProcessingException
     */
    public void sendMessage(MailTO mailTO) throws JsonProcessingException {

        String jsonMessage = new ObjectMapper().writeValueAsString(mailTO);
        System.out.println("Sending message: " + jsonMessage);

        jmsTemplate.convertAndSend("mailerQueue", jsonMessage);

    }

}
