package com.s21.devops.sample.bookingservice.Service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class RabbitConsumer {

    @Autowired
    private MonitoringService monitoringService;

    // queue.name - bu sizning RabbitConfiguration dagi navbat nomi
    @RabbitListener(queues = "${queue.name}")
    public void receiveMessage(String message) {
        // Xabar kelganda metrikani oshiramiz
        monitoringService.incrementProcessedMessages();
        
        System.out.println("Xabar qayta ishlandi: " + message);
    }
}