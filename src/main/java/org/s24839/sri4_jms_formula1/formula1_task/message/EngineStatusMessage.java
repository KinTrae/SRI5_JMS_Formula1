package org.s24839.sri4_jms_formula1.formula1_task.message;

import lombok.*;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import tools.jackson.databind.ext.javatime.deser.LocalDateTimeDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class EngineStatusMessage {
    private static long idIndex = 0;

    private long id;

    private double engineTemperature;
    private double oilPressure;
    private double tirePressure;

    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime timestamp;


    public static long getNextId() {
        return idIndex++;
    }

}
