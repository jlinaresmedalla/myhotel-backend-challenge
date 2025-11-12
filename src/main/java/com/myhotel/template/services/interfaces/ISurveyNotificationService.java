package com.myhotel.template.services.interfaces;

import com.myhotel.template.models.MessageResult;

public interface ISurveyNotificationService {
    MessageResult notifyGuest(Long surveyResponseId);
}
