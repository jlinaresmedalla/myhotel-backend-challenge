package com.myhotel.template.services;

import com.myhotel.template.exceptions.TemplateDataNotFoundException;
import com.myhotel.template.models.EmailTemplate;
import com.myhotel.template.projections.EmailTemplateDataProjection;
import com.myhotel.template.repositories.SurveyResultRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmailTemplateService {

    private static final String DEFAULT_SUBJECT = "Thank you for your feedback!";

    private final SurveyResultRepository repository;

    public EmailTemplateService(SurveyResultRepository repository){
        this.repository = repository;
    }

    public EmailTemplate buildTemplate(Long surveyResponseId) {
        EmailTemplateDataProjection templateDataProjection = resolveTemplateData(surveyResponseId);
        String body = String.format(
                "Thanks %s for answering our survey. Kind regards, %s!",
                templateDataProjection.getGuestName(),
                templateDataProjection.getHotelName());
        return new EmailTemplate(
                templateDataProjection.getHotelName(),
                templateDataProjection.getGuestEmail(),
                DEFAULT_SUBJECT,
                body
        );
    }

    private EmailTemplateDataProjection resolveTemplateData(Long surveyResponseId) {
        return Optional.ofNullable(repository.findEmailTemplateDataBySurveyResultId(surveyResponseId))
                .orElseThrow(() -> new TemplateDataNotFoundException(surveyResponseId));
    }
}
