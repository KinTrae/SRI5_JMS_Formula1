package org.s24839.sri4_jms_formula1.formula1_task.receiver;

import lombok.RequiredArgsConstructor;
import org.s24839.sri4_jms_formula1.formula1_task.config.JmsConfig;
import org.s24839.sri4_jms_formula1.formula1_task.message.EngineStatusMessage;
import org.s24839.sri4_jms_formula1.formula1_task.message.TechnicalEngingeStatusMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class EngineStatusMessageRouter {
    private static final Logger LOG = LoggerFactory.getLogger(EngineStatusMessageRouter.class);
    private final JmsTemplate jmsTemplate;

    @JmsListener(destination = JmsConfig.ENGINE_STATUS_TOPIC, containerFactory = "topicConnectionFactory")
    public void receiveMessage(@Payload EngineStatusMessage message) {
        LOG.info("Received and rooting message: {}", message);

        TechnicalEngingeStatusMessage technicalMessage = new TechnicalEngingeStatusMessage();
        technicalMessage.setId(message.getId());
        technicalMessage.setTimeStamp(LocalDateTime.now());
        String additionalMessage = "";

        if (message.getEngineTemperature() > 120) {
            technicalMessage.setEngineOverheating(true);
            if (message.getEngineTemperature() > 130) {
                additionalMessage += "EngineOverheating, pit stop immediately! ";
            }
        }

        if (message.getOilPressure() > 1) {
            technicalMessage.setOilPressureBad(true);
            if (message.getOilPressure() > 2) {
                additionalMessage += "OilPressure too high, pit stop immediately! ";
            }
        }

        if (message.getTirePressure() < 2 || message.getTirePressure() > 2.5) {
            technicalMessage.setTirePressureBad(true);
            if (message.getTirePressure() < 1.8 || message.getTirePressure() > 3.0) {
                additionalMessage += "Tire pressure critical, pit stop immediately! ";
            }
        }

        if (!additionalMessage.isBlank()) {
            technicalMessage.setMessage(additionalMessage);
            jmsTemplate.convertAndSend(JmsConfig.TECHNICAL_ERRORS_BOLID_QUEUE, technicalMessage);
        }
        if (technicalMessage.isEngineOverheating() || technicalMessage.isOilPressureBad() || technicalMessage.isTirePressureBad()) {
            jmsTemplate.convertAndSend(JmsConfig.TECHNICAL_ERRORS_MECHANICS_QUEUE, technicalMessage);
        }

    }
}
