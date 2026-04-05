package com.workflow.demo.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class SignedUrlResponse {
    @JsonProperty("signedURL")
    private String signedUrl;
}
