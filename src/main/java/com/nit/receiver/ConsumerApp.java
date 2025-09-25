package com.nit.receiver;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumerApp {

    @KafkaListener(topics = "${topic.name}", groupId = "grp4")
    public void readMessage(String msg) {
        System.out.println("Received Message :: " + msg);
    }
}
