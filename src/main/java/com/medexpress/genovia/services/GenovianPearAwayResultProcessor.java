package com.medexpress.genovia.services;

import java.util.List;

import com.medexpress.genovia.model.ConsultAnswer;
import com.medexpress.genovia.model.ConsultAnswerBoolean;
import com.medexpress.genovia.model.ConsultAnswerLong;
import com.medexpress.genovia.model.ConsultAnswerText;
import com.medexpress.genovia.model.Consultation;

import io.quarkus.panache.common.Sort;


public class GenovianPearAwayResultProcessor {

    public static void processResult(Consultation consultation) {
        List<ConsultAnswer> answers = ConsultAnswer.list("consultationId", Sort.by("progression"), consultation.id);
        if (answers == null || answers.isEmpty()) {
            return;
        }
        String pros = "";
        String cons = "";
        Integer score = 0;
        Integer answerCount = 0;
        for (var answer : answers) {
            if (answer.progression == 1) {
                if (answer instanceof ConsultAnswerText) {
                    String text = ((ConsultAnswerText) answer).answer;
                    if (text != null && !text.isBlank()) {
                        pros += String.format("The customer is experiencing %s symptoms.\n", text);
                        score += 2;
                    }
                    answerCount++;
                }
            } else if (answer.progression == 2) {
                if (answer instanceof ConsultAnswerLong) {
                    Long value = ((ConsultAnswerLong) answer).answer;
                    if (value != null) {
                        if (value >= 7) {
                            pros += "The customer rates their symptoms as severe.\n";
                            score += 3;
                        } else if (value >= 4) {
                            pros += "The customer rates their symptoms as moderate.\n";
                            score += 2;
                        } else {
                            cons += "The customer rates their symptoms as mild.\n";
                            score -= 1;
                        }
                        answerCount++;
                    }
                }
            } else if (answer.progression == 3) {
                if (answer instanceof ConsultAnswerBoolean) {
                    Boolean value = ((ConsultAnswerBoolean) answer).answer;
                    if (value != null) {
                        if (value) {
                            cons += "The customer is allergic to the treatment.\n";
                            score -= 5;
                        } else {
                            pros += "The customer is not allergic to the treatment.\n";
                            score += 1;
                        }
                        answerCount++;
                    }
                }
            }
        }
        if (answerCount == 3) {
            consultation.resultRecommended = score > 5; 
        } else {
            consultation.resultRecommended = false;
            cons += "More information is required.";
        };
        consultation.resultPros = pros;
        consultation.resultCons = cons;
        consultation.persistAndFlush();
    }
}
