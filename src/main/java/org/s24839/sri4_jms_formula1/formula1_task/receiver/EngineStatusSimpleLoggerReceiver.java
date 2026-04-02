package org.s24839.sri4_jms_formula1.formula1_task.receiver;

import org.s24839.sri4_jms_formula1.formula1_task.config.JmsConfig;
import org.s24839.sri4_jms_formula1.formula1_task.message.EngineStatusMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class EngineStatusSimpleLoggerReceiver {
    private static final Logger LOG = LoggerFactory.getLogger(EngineStatusSimpleLoggerReceiver.class.getName());

    @JmsListener(destination = JmsConfig.ENGINE_STATUS_TOPIC, containerFactory = "topicConnectionFactory")
    public void receiveMessage(@Payload EngineStatusMessage message) {
        LOG.info("Received engine status message.\nTimestamp: {}\nEngine temperature: {} \nTire pressure: {}\n Oil pressure: {}",
                message.getTimestamp(), message.getEngineTemperature(), message.getTirePressure(), message.getOilPressure());
    }
}
