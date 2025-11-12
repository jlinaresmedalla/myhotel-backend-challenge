package com.myhotel.template.services;
import com.myhotel.template.models.EmailTemplate;
import com.myhotel.template.models.MessageResult;
import com.myhotel.template.services.interfaces.ISurveyNotificationService;
import org.springframework.stereotype.Service;

@Service
public class SurveyNotificationService implements ISurveyNotificationService {

    private final EmailSenderService emailSenderService;
    private final EmailTemplateService emailTemplateService;

    public SurveyNotificationService(EmailSenderService emailSenderService, EmailTemplateService emailTemplateService) {
        this.emailSenderService = emailSenderService;
        this.emailTemplateService = emailTemplateService;
    }

    @Override
    public MessageResult notifyGuest(Long surveyResponseId) {
        EmailTemplate template = emailTemplateService.buildTemplate(surveyResponseId);
        return emailSenderService.sendEmail(
                template.senderName(),
                template.recipientEmail(),
                template.subject(),
                template.body());
    }
}
