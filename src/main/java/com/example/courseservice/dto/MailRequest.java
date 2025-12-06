package com.example.courseservice.dto;

import lombok.Data;

@Data
public class MailRequest {
    String to;
    String subject;
    String body;
}
