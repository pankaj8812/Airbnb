package com.example.Airbnb.saga;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class SagaEventPublisher {
    private static final String SAGA_QUEUE = "saga:events";
    private RedisTemplate<String, String> redisTemplate;
    private ObjectMapper objectMapper;

    public void publishEvent(String eventType, String sagaStep, Map<String, Object> payload){
        SagaEvent sagaEvent = SagaEvent.builder()
                .sagaId(UUID.randomUUID().toString())
                .eventType(eventType)
                .step(sagaStep)
                .payload(payload)
                .timestamp(LocalDate.now())
                .status(SagaEvent.SagaStatus.PENDING)
                .build();

        try{
            String eventJson = objectMapper.writeValueAsString(sagaEvent);
            redisTemplate.opsForList().rightPush(SAGA_QUEUE, eventJson);
        }catch (Exception e) {
            throw new RuntimeException("Failed to publish saga event", e);
        }

    }

}
