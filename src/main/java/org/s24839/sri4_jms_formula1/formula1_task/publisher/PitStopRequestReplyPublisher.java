package org.s24839.sri4_jms_formula1.formula1_task.publisher;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.s24839.sri4_jms_formula1.formula1_task.config.JmsConfig;
import org.s24839.sri4_jms_formula1.formula1_task.message.PitStopRequestMessage;
import org.s24839.sri4_jms_formula1.formula1_task.message.PitStopRequestResponseMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class PitStopRequestReplyPublisher {
    private static final Logger LOG = LoggerFactory.getLogger(PitStopRequestReplyPublisher.class);

    private final JmsTemplate jmsTemplate;
    private final JmsMessagingTemplate jmsMessagingTemplate;

    @PostConstruct
    public void init() {
        jmsMessagingTemplate.setJmsTemplate(jmsTemplate);
    }

    @Scheduled(fixedRate = 20000)
    public void sendMessage() {
        PitStopRequestMessage message = PitStopRequestMessage.builder()
                .id(PitStopRequestMessage.nextId())
                .timestamp(LocalDateTime.now())
                .message("Please let me pitstop <3")
                .build();

        LOG.info("Sending pit stop request: {}", message);
        PitStopRequestResponseMessage responseMessage = jmsMessagingTemplate.convertSendAndReceive(JmsConfig.PERMISSION_FOR_PITSTOP_QUEUE, message, PitStopRequestResponseMessage.class);
        LOG.info("Receiving response for pit stop request: {}", responseMessage.isDecision());
    }
}
