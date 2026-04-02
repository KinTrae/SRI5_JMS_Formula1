package org.s24839.sri4_jms_formula1.formula1_task.publisher;

import lombok.RequiredArgsConstructor;
import org.s24839.sri4_jms_formula1.formula1_task.config.JmsConfig;
import org.s24839.sri4_jms_formula1.formula1_task.message.EngineStatusMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

import static org.s24839.sri4_jms_formula1.formula1_task.message.EngineStatusMessage.getNextId;

@Component
@RequiredArgsConstructor
public class EngineStatusMessagePublisher {
    private static final Logger LOG = LoggerFactory.getLogger(EngineStatusMessagePublisher.class);
    private final JmsTemplate jmsTemplate;

    @Scheduled(fixedRate = 10000)
    public void publishEngineStatusMessage() {
        EngineStatusMessage message = EngineStatusMessage.builder()
                .id(getNextId())
                .engineTemperature(getFakeEngineTemperature())
                .oilPressure(getFakeOilPressure())
                .tirePressure(getFakeTirePressure())
                .timestamp(LocalDateTime.now())
                .build();

        jmsTemplate.convertAndSend(JmsConfig.ENGINE_STATUS_TOPIC, message);
        LOG.info("Engine status message sent: {}", message);
    }

    private double getFakeOilPressure() {
        return randomDouble(0.5, 2.5);
    }

    private double getFakeTirePressure() {
        return randomDouble(1.8, 3.5);
    }

    private double getFakeEngineTemperature() {
        return randomDouble(100, 140);
    }

    private static double randomDouble(double min, double max) {
        return ThreadLocalRandom.current().nextDouble(min, max);
    }
}
