package org.example.controller;

import org.example.factory.ContentFactory;
import org.example.factory.FactoryProducer;
import org.example.model.Survey;

public class SurveyController {
    public void createSurvey(String surveyType) {
        ContentFactory factory = FactoryProducer.getFactory("survey");
        Survey survey = (Survey) factory.createContent(surveyType);
        System.out.println("Tạo khảo sát thành công: " + survey);
    }
}
