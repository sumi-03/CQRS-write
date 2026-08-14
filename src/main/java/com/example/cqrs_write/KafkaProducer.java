package com.example.cqrs_write;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducer {

    private static final String TOPIC = "cqrs-topic";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void sendMessage(BookDTO bookDTO) {
        // BookDTO를 JSON 문자열로 변환
        String message = objectMapper.writeValueAsString(bookDTO);

        // Kafka 메시지 key로 bid를 사용
        String key = String.valueOf(bookDTO.getBid());

        kafkaTemplate.send(TOPIC, key, message)
                .whenComplete((result, exception) -> {
                    if (exception != null) {
                        log.error(
                                "Kafka 메시지 전송 실패. topic={}, key={}, message={}",
                                TOPIC,
                                key,
                                message,
                                exception
                        );
                        return;
                    }

                    log.info(
                            "Kafka 메시지 전송 성공. topic={}, partition={}, offset={}, key={}, message={}",
                            TOPIC,
                            result.getRecordMetadata().partition(),
                            result.getRecordMetadata().offset(),
                            key,
                            message
                    );
                });
    }
}
