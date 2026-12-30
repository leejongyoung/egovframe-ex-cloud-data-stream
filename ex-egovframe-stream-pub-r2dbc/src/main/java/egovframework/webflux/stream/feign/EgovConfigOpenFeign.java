package egovframework.webflux.stream.feign;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * OpenFeign 설정
 */
@Configuration
@EnableFeignClients("egovframework.webflux.stream.feign")
public class EgovConfigOpenFeign {
}
