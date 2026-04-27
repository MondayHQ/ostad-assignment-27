package com.zubayer.cvevaluator.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.zubayer.cvevaluator.service.CVEvaluatorService;

// Local Imports
import com.zubayer.cvevaluator.dto.CVEvaluationResponse;

import java.io.IOException;

@RestController
@RequestMapping(path = "/api/v1")
public class CVEvaluatorController {

    private final CVEvaluatorService service;

    public CVEvaluatorController(CVEvaluatorService service) {
        this.service = service;
    }

    @PostMapping(path = "/evaluate-cv", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CVEvaluationResponse> evaluateCVEvaluator(@RequestPart("file") MultipartFile file) throws IOException {
        CVEvaluationResponse response = service.evaluateCV(file);

        return ResponseEntity.ok(response);
    }

}
