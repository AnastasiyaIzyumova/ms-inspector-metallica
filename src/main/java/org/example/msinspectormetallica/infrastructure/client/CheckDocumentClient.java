package org.example.msinspectormetallica.infrastructure.client;

import org.example.msinspectormetallica.infrastructure.client.cleintEntity.FeignCheckRequest;
import org.example.msinspectormetallica.infrastructure.client.cleintEntity.FeignCheckResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "checkDocumentClient", url = "localhost:8081/api/check/v1/")
public interface CheckDocumentClient {

    @PostMapping(value = "/checkDocument", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    FeignCheckResponse checkDocument(@RequestHeader("x-token") String token, @RequestBody FeignCheckRequest feignCheckRequest);

}

