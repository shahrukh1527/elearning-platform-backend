package com.apexon.upskill.template.service;

import com.apexon.upskill.exception.InsufficientQuestionsException;
import com.apexon.upskill.mcq.repository.QuestionRepository;
import com.apexon.upskill.template.dto.TemplateRequestDTO;
import com.apexon.upskill.template.dto.TemplateResponseDTO;
import com.apexon.upskill.template.dto.TopicQuestionCountsDTO;
import com.apexon.upskill.template.entity.Template;
import com.apexon.upskill.template.repository.TemplateRepository;
import com.apexon.upskill.template.util.TemplateMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TemplateServiceImpl implements  TemplateService{

    @Autowired
    private TemplateRepository templateRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public TemplateResponseDTO createTemplate(TemplateRequestDTO dto) {

        for (TopicQuestionCountsDTO item : dto.getTopicQuestionCounts()) {
            long availableCount = questionRepository.countByTopicAndLevel(item.getTopicId(), item.getQuestionLevel());
            if (availableCount < item.getCount()) {
                throw new InsufficientQuestionsException(
                        "Not enough questions for topicId: " + item.getTopicId() +
                                ", level: " + item.getQuestionLevel() +
                                ". Requested: " + item.getCount() + ", Available: " + availableCount
                );
            }
        }

        Template template  = TemplateMapper.toEntity(dto);
        return TemplateMapper.toResponseDTO(templateRepository.save(template));
    }

    @Override
    public List<TemplateResponseDTO> getAllTemplates() {
        List<Template> templates = templateRepository.findAll();

        return templates.stream()
                .map(TemplateMapper::toResponseDTO) // assuming toResponseDTO is in the same service class
                .collect(Collectors.toList());
    }


}
