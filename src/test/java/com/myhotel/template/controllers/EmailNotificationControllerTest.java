package com.myhotel.template.controllers;

import com.myhotel.template.models.ApiResponse;
import com.myhotel.template.models.MessageResult;
import com.myhotel.template.services.interfaces.ISurveyNotificationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EmailNotificationControllerTest {

    private final ISurveyNotificationService notificationService = Mockito.mock(ISurveyNotificationService.class);
    private final EmailNotificationController controller = new EmailNotificationController(notificationService);

    @Test
    @DisplayName("sendNotification wraps MessageResult in ApiResponse.success")
    void sendNotificationSuccess() {
        MessageResult messageResult = new MessageResult("Hotel B", "Thanks", "guest@mail.com", "body");
        when(notificationService.notifyGuest(5L)).thenReturn(messageResult);

        ResponseEntity<ApiResponse<MessageResult>> response = controller.sendNotification(5L);

        assertEquals(200, response.getStatusCode().value());
        ApiResponse<?> body = response.getBody();
        assertTrue(body.success());
        MessageResult data = (MessageResult) body.data();
        assertEquals("guest@mail.com", data.to());
        verify(notificationService).notifyGuest(5L);
    }

    @Test
    @DisplayName("sendNotification propagates IllegalArgumentException so GlobalExceptionHandler can translate it")
    void sendNotificationFailure() {
        when(notificationService.notifyGuest(7L)).thenThrow(new IllegalArgumentException("Invalid survey id"));

        IllegalArgumentException ex = org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class,
                () -> controller.sendNotification(7L));
        assertEquals("Invalid survey id", ex.getMessage());
        verify(notificationService).notifyGuest(7L);
    }
}
