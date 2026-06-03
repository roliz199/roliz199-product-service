package com.example.demo.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseReporteDTO {

    private Integer status;
    private String message;
    private String fileName;
    private String fileBase64;
}