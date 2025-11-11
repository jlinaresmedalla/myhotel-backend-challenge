package com.myhotel.template.services;

import com.myhotel.template.projections.EmailTemplateDataProjection;
import com.myhotel.template.repositories.SurveyResultRepository;
import org.springframework.stereotype.Service;

@Service
public class EmailTemplateService {

    private final SurveyResultRepository repository;

    public EmailTemplateService(SurveyResultRepository repository){
        this.repository = repository;
    }

    public EmailTemplateDataProjection getTemplateData(Long surveyResponseId) {
        return repository.findEmailTemplateDataBySurveyResultId(surveyResponseId);
    }

    public String getRecipe(Long surveyResponseId) {
        EmailTemplateDataProjection templateDataProjection =  this.getTemplateData(surveyResponseId);
        return templateDataProjection.getGuestEmail();
    }


    public String buildMailMessage(Long surveyResponseId) {
        EmailTemplateDataProjection templateDataProjection =  this.getTemplateData(surveyResponseId);
        return String.format("Thanks %s for answering our survey. Kind regards, %s!",
                templateDataProjection.getGuestName(),
                templateDataProjection.getHotelName());
    }

    public String getSenderName(Long surveyResponseId) {
        EmailTemplateDataProjection templateData =  this.getTemplateData(surveyResponseId);
        return templateData.getHotelName();
    }
}
