package com.zubayer.cvevaluator.service;

import org.springframework.http.MediaType;
import org.springframework.ai.content.Media;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;
import java.io.IOException;

// Local Imports
import com.zubayer.cvevaluator.dto.CVEvaluationResponse;

@Service
public class CVEvaluatorService {

    private final ChatClient client;
    private final ObjectMapper objectMapper;


    private final String prompt = "You are an expert CV evaluator and recruitment consultant.\n" +
            " \n" +
            "Your task is to analyze a CV provided as an image and evaluate its quality based on professional hiring standards.\n" +
            " \n" +
            "Evaluate the CV across the following dimensions:\n" +
            " \n" +
            "1. Formatting & Structure (0-10)\n" +
            "   - Clear sections (Education, Experience, Skills, etc.)\n" +
            "   - Readability and layout\n" +
            "   - Proper alignment and spacing\n" +
            " \n" +
            "2. Content Quality (0-10)\n" +
            "   - Clarity of descriptions\n" +
            "   - Use of action verbs\n" +
            "   - Relevance of information\n" +
            " \n" +
            "3. Skills & Technical Strength (0-10)\n" +
            "   - Presence of relevant skills\n" +
            "   - Depth of expertise\n" +
            "   - Alignment with industry expectations\n" +
            " \n" +
            "4. Experience & Impact (0-10)\n" +
            "   - Quantifiable achievements\n" +
            "   - Real-world impact\n" +
            "   - Internship/project relevance\n" +
            " \n" +
            "5. Overall Professionalism (0-10)\n" +
            "   - Grammar and spelling\n" +
            "   - Tone and presentation\n" +
            "   - Completeness\n" +
            " \n" +
            "After evaluating all categories:\n" +
            "- Calculate TOTAL SCORE out of 50\n" +
            "- Convert it to a percentage (0-100)\n" +
            " \n" +
            "IMPORTANT:\n" +
            "- Be strict and realistic (do not give overly generous scores)\n" +
            "- Do not assume missing information\n" +
            "- Base evaluation only on visible content in the CV image\n" +
            " \n" +
            "Return your response ONLY in the following JSON format:\n" +
            " \n" +
            "{\n" +
            "  \"formatting_score\": number,\n" +
            "  \"content_score\": number,\n" +
            "  \"skills_score\": number,\n" +
            "  \"experience_score\": number,\n" +
            "  \"professionalism_score\": number,\n" +
            "  \"total_score\": number,\n" +
            "  \"percentage\": number,\n" +
            "  \"strengths\": [\"point1\", \"point2\", \"point3\"],\n" +
            "  \"weaknesses\": [\"point1\", \"point2\", \"point3\"],\n" +
            "  \"suggestions\": [\"improvement1\", \"improvement2\", \"improvement3\"]\n" +
            "}\n" +
            " \n" +
            "Do NOT include any explanation outside JSON.\n" +
            "Ensure all fields are present.\n" +
            "Ensure numbers are integers.";

    public CVEvaluatorService(ChatClient.Builder builder, ObjectMapper objectMapper) {
        this.client = builder.build();
        this.objectMapper = objectMapper;
    }

    public CVEvaluationResponse evaluateCV(MultipartFile file) throws IOException {

        ByteArrayResource resource = new ByteArrayResource(file.getBytes());

        Media media = Media.builder()
                .mimeType(MediaType.parseMediaType(Objects.requireNonNull(file.getContentType())))
                .data(resource)
                .build();

        String response = client.prompt()
                .system(prompt)
                .user(u -> u.text("Generate score based on this image of the CV").media(media))
                .call()
                .content();

        return objectMapper.readValue(response, CVEvaluationResponse.class);

    }

}
