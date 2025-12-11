package com.apexon.upskill.template.util;

import com.apexon.upskill.template.dto.TemplateRequestDTO;
import com.apexon.upskill.template.dto.TemplateResponseDTO;
import com.apexon.upskill.template.dto.TopicQuestionCountsDTO;
import com.apexon.upskill.template.entity.Template;
import com.apexon.upskill.template.entity.TemplateTopicQuestionCount;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TemplateMapper {
    public static Template toEntity(TemplateRequestDTO dto) {
        Template template = new Template();
        template.setTemplateName(dto.getTemplateName());
        template.setSkillId(dto.getSkillId());

        List<TemplateTopicQuestionCount> counts = new ArrayList<>();
        for (TopicQuestionCountsDTO o : dto.getTopicQuestionCounts()) {
            TemplateTopicQuestionCount count = new TemplateTopicQuestionCount();
            count.setCount(o.getCount());
            count.setTopicId(o.getTopicId());
            count.setQuestionLevel(o.getQuestionLevel());
            count.setTemplate(template);

            counts.add(count);
        }
        template.setTopicQuestionCounts(counts);
        return template;
    }

    public static TemplateResponseDTO toResponseDTO(Template template) {
        List<TopicQuestionCountsDTO> opts = template.getTopicQuestionCounts().stream()
                .map(o -> {
                    TopicQuestionCountsDTO dto = new TopicQuestionCountsDTO();
                    dto.setCount(o.getCount());
                    dto.setTopicId(o.getTopicId());
                    dto.setQuestionLevel(o.getQuestionLevel());
                    return dto;
                }).collect(Collectors.toList());
        return new TemplateResponseDTO(template.getId(), template.getTemplateName(), opts);
    }
}
