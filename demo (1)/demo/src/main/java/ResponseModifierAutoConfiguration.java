package com.company.responsemodifier;

import com.company.responsemodifier.advice.ResponseModifierAdvice;
import com.company.responsemodifier.properties.ResponseModifierProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.*;

@Configuration
@EnableConfigurationProperties(ResponseModifierProperties.class)
@ConditionalOnProperty(name="response.modifier.enabled", havingValue="true")
public class ResponseModifierAutoConfiguration {

    @Bean
    public ResponseModifierAdvice responseModifierAdvice(ResponseModifierProperties props) {
        return new ResponseModifierAdvice(props);
    }
}

