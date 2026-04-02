package org.s24839.sri4_jms_formula1.formula1_task.receiver;

import jakarta.jms.Destination;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import lombok.RequiredArgsConstructor;
import org.s24839.sri4_jms_formula1.formula1_task.config.JmsConfig;
import org.s24839.sri4_jms_formula1.formula1_task.message.PitStopRequestMessage;
import org.s24839.sri4_jms_formula1.formula1_task.message.PitStopRequestResponseMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

@Component
@RequiredArgsConstructor
public class PitStopRequestReceiver {
    private static final Logger LOG = LoggerFactory.getLogger(PitStopRequestReceiver.class);
    private final JmsTemplate jmsTemplate;

    @JmsListener(destination = JmsConfig.PERMISSION_FOR_PITSTOP_QUEUE, containerFactory = "queueConnectionFactory")
    public void receiveMessage(@Payload PitStopRequestMessage message, Message messageObject) throws JMSException {
        LOG.info("Received pit stop request message: {}", message);

        PitStopRequestResponseMessage response = PitStopRequestResponseMessage.builder()
                .id(PitStopRequestResponseMessage.getNextId())
                .correlationId(message.getId())
                .decision(getRandomBoolean())
                .timestamp(LocalDateTime.now())
                .build();

        Destination replyTo = messageObject.getJMSReplyTo();
        jmsTemplate.convertAndSend(replyTo, response);
    }

    private boolean getRandomBoolean() {
        return ThreadLocalRandom.current().nextBoolean();
    }

}
