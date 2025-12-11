package com.apexon.upskill.template.dto;

import com.apexon.upskill.mcq.entity.QuestionLevel;
import lombok.Data;

@Data
public class TopicQuestionCountsDTO {
    private Long topicId;
    private Integer count;
    private QuestionLevel questionLevel;
}
