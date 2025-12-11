package com.apexon.upskill.template.entity;

import com.apexon.upskill.mcq.entity.QuestionLevel;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "template_topic_question_counts")
@Data
@ToString
public class TemplateTopicQuestionCount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "topic_id", nullable = false)
    private Long topicId;

    @Column(name = "count", nullable = false)
    private Integer count;

    @Enumerated(EnumType.STRING)
    @Column(name = "question_level",nullable = false)
    private QuestionLevel questionLevel;

    @ManyToOne
    @JoinColumn(name = "template_id", nullable = false)
    private Template template;
}
