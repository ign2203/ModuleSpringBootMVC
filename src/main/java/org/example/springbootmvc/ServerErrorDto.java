package org.example.springbootmvc;

import java.time.LocalDateTime;
import java.util.List;

public record ServerErrorDto(
        String message,

        List<String> details,

        LocalDateTime dataTime) {

}
