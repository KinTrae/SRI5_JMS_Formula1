package org.s24839.sri4_jms_formula1.formula1_task.message;

import lombok.*;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import tools.jackson.databind.ext.javatime.deser.LocalDateTimeDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
public class TechnicalEngingeStatusMessage {
    private static long idIndex;

    private long id;

    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime timeStamp;

    private boolean isEngineOverheating;
    private boolean isOilPressureBad;
    private boolean isTirePressureBad;
    private String message;

    public static long getNextId() {
        return idIndex++;
    }
}
