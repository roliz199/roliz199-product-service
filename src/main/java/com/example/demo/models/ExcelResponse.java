package com.example.demo.models;

public class ExcelResponse {

    private int status;
    private String message;
    private String fileName;
    private String fileBase64;

    public ExcelResponse(int status, String message, String fileName, String fileBase64) {
        this.status = status;
        this.message = message;
        this.fileName = fileName;
        this.fileBase64 = fileBase64;
    }

    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public String getFileName() { return fileName; }
    public String getFileBase64() { return fileBase64; }
}