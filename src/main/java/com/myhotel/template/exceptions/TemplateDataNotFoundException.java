package com.myhotel.template.exceptions;

public class TemplateDataNotFoundException extends RuntimeException {

    public TemplateDataNotFoundException(Long surveyResponseId) {
        super("Template data not found for survey response id=" + surveyResponseId);
    }
}
