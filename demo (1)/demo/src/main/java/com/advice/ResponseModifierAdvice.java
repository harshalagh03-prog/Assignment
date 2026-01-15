package com.company.responsemodifier.advice;

import com.company.responsemodifier.engine.ResponseModificationEngine;
import com.company.responsemodifier.properties.ResponseModifierProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.*;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.Map;

@RestControllerAdvice
public class ResponseModifierAdvice implements ResponseBodyAdvice<Object> {

    private final ResponseModificationEngine engine;
    private final ObjectMapper mapper = new ObjectMapper();

    public ResponseModifierAdvice(ResponseModifierProperties props) {
        this.engine = new ResponseModificationEngine(props.getRules());
    }

    @Override
    public boolean supports(MethodParameter returnType,
                            Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {

        if (body == null) return null;

        Map<String,Object> map = mapper.convertValue(body, Map.class);
        return engine.modify(map);
    }
}

