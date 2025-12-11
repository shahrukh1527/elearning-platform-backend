package com.apexon.upskill.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.http.HttpResponse;

@Component
public class TopicServiceClient {
    @Autowired
    private RestTemplate restTemplate;

    public void validateTopic(Long topicId,Long skillId){
        String url = "http://localhost:8080/upskill/skill/mcq/"+ skillId;

        TopicResponse response = restTemplate.getForObject(url, TopicResponse.class);
        if(response ==null){
            throw new SkillNotFoundException("Skill not found "+ skillId);
        }

        if(!response.getTopicIds().contains(topicId)){
            throw new TopicNotFoundException("Topic mismatch for topic Id "+topicId);
        }
    }

}
