package com.s21.devops.sample.paymentservice.Service; // O'zingizning paketingiz nomini yozing

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class MonitoringService {

    // Metrikalar uchun o'zgaruvchilar
    private final Counter rabbitSentCounter;
    private final Counter rabbitProcessedCounter;
    private final Counter bookingCounter;
    private final Counter gatewayRequestCounter;
    private final Counter authRequestCounter;

    public MonitoringService(MeterRegistry registry) {
        // Prometheus-da ko'rinadigan nomlar bilan metrikalarni ro'yxatdan o'tkazamiz
        this.rabbitSentCounter = registry.counter("app_rabbitmq_messages_sent_total");
        this.rabbitProcessedCounter = registry.counter("app_rabbitmq_messages_processed_total");
        this.bookingCounter = registry.counter("app_bookings_total");
        this.gatewayRequestCounter = registry.counter("app_gateway_requests_total");
        this.authRequestCounter = registry.counter("app_auth_requests_total");
    }

    // Metrikalarni oshirish uchun metodlar
    public void incrementSentMessages() { rabbitSentCounter.increment(); }
    public void incrementProcessedMessages() { rabbitProcessedCounter.increment(); }
    public void incrementBookings() { bookingCounter.increment(); }
    public void incrementGatewayRequests() { gatewayRequestCounter.increment(); }
    public void incrementAuthRequests() { authRequestCounter.increment(); }
}