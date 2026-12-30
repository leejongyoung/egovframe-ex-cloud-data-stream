package egovframework.webflux.stream.file;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Sinks;

/**
 * line-topic 수신 → WebSocket(/ws/file) 전달
 */
@Slf4j
@RequiredArgsConstructor
@Configuration
public class EgovConsumerFileLine {

    private final Sinks.Many<String> sinkFile;
    private final ObjectMapper objectMapper;

    @Bean
    public Consumer<String> fileLine() {
        return payload -> {
            log.debug("===> Received File message: {}", payload);

            Map<String, Object> fileStreamLineMap = new HashMap<>();
            fileStreamLineMap.put("category", "file_line");
            fileStreamLineMap.put("lineData", payload);

            String result = "{\"category\":\"\"}";
            try {
                result = objectMapper.writeValueAsString(fileStreamLineMap);
            } catch (JacksonException e) {
                log.error(e.getMessage());
            }
            log.debug("websocket send file info : {}", result);

            sinkFile.emitNext(result, Sinks.EmitFailureHandler.FAIL_FAST);
        };
    }

}
