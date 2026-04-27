package com.zubayer.cvevaluator.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CVEvaluationResponse {

    @JsonProperty("formatting_score")
    private Double formattingScore;

    @JsonProperty("content_score")
    private Double contentScore;

    @JsonProperty("skills_score")
    private Double skillsScore;

    @JsonProperty("experience_score")
    private Double experienceScore;

    @JsonProperty("professionalism_score")
    private Double professionalismScore;

    @JsonProperty("total_score")
    private Double totalScore;

    @JsonProperty("percentage")
    private Double percentage;

    @JsonProperty("strengths")
    private List<String> strengths;

    @JsonProperty("weaknesses")
    private List<String> weaknesses;

    @JsonProperty("suggestions")
    private List<String> suggestions;

}
