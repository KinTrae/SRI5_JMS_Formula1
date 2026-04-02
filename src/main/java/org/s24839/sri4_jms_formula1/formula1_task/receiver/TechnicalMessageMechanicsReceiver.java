package org.s24839.sri4_jms_formula1.formula1_task.receiver;

import org.s24839.sri4_jms_formula1.formula1_task.config.JmsConfig;
import org.s24839.sri4_jms_formula1.formula1_task.message.TechnicalEngingeStatusMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class TechnicalMessageMechanicsReceiver {
    private static final Logger LOG = LoggerFactory.getLogger(TechnicalMessageMechanicsReceiver.class);

    @JmsListener(destination = JmsConfig.TECHNICAL_ERRORS_MECHANICS_QUEUE, containerFactory = "queueConnectionFactory")
    public void receiveMessage(@Payload TechnicalEngingeStatusMessage message) {
        LOG.info("Received technical params:\nEngineOverheated: {}\nOilPressureBad: {}\n TirePressureBad: {}", message.isEngineOverheating(), message.isOilPressureBad(), message.isTirePressureBad());
    }
}
