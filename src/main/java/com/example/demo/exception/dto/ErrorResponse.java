package com.example.demo.exception.dto;

public class ErrorResponse {

    private String mensaje;
    private int codigo;
    private String timestamp;

    public ErrorResponse(String mensaje, int codigo) {
        this.mensaje = mensaje;
        this.codigo = codigo;
        this.timestamp = java.time.LocalDateTime.now().toString();
    }

    public String getMensaje() {
        return mensaje;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTimestamp() {
        return timestamp;
    }
}