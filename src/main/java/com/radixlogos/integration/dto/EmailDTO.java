package com.radixlogos.integration.dto;

public record EmailDTO(
        String fromEmail,
        String fromName,
        String replyTo,
        String to,
        String subject,
        String body,
        String contentType

) {
}
