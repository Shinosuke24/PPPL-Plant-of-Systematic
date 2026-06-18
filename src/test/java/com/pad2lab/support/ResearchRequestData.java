package com.pad2lab.support;

public record ResearchRequestData(
    String email,
    String fullName,
    String nim,
    String institutionName,
    String whatsappNumber,
    String supervisorName,
    String schedule
) {
}
