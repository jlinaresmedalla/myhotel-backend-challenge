package com.myhotel.template.models;

import java.util.Objects;

public record EmailTemplate(String senderName, String recipientEmail, String subject, String body) {
}
