package com.pedroalmeida.api;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class HelloConsumer {

    //A ANOTACAO KAFKA LISTENER, SERVE PARA DIZER QUAL TOPICO ELE VAI OUVIR
    @KafkaListener(topics = "hello-topic", groupId = "group-1")
    public void receiveMessage(String message){
        System.out.println("Eu escutei a mensagem: " + message);
    }

}
