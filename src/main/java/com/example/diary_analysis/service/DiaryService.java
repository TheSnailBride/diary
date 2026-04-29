package com.example.diary_analysis.service;

import com.example.diary_analysis.dto.DiaryDTO;
import com.example.diary_analysis.entity.DiaryEntity;
import com.example.diary_analysis.repository.DiaryRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DiaryService {
    private final DiaryRepository diaryRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${file.upload.path}")
    private String uploadPath;

    @Value("${flask.api.url}")
    private String flaskApiUrl;

    private static final List<String> ALLOWED_EXTENSIONS = List.of("jpg", "jpeg", "png", "gif", "webp");

    @Transactional
    public void saveDiary(DiaryDTO diaryDTO, MultipartFile file) throws IOException {
        String diaryText = diaryDTO.getDiary();
        if (diaryText != null && !diaryText.isEmpty()) {
            analyzeEmotion(diaryDTO, diaryText);
        }

        if (file != null && !file.isEmpty()) {
            String originalName = file.getOriginalFilename();
            String ext = "";
            if (originalName != null && originalName.contains(".")) {
                ext = originalName.substring(originalName.lastIndexOf('.') + 1).toLowerCase();
            }
            if (!ALLOWED_EXTENSIONS.contains(ext)) {
                throw new IllegalArgumentException("허용되지 않는 파일 형식입니다. (jpg, jpeg, png, gif, webp만 가능)");
            }

            File dir = new File(uploadPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = UUID.randomUUID() + "_" + originalName;
            File saveFile = new File(uploadPath, fileName);
            file.transferTo(saveFile);
            diaryDTO.setFileName(fileName);
            diaryDTO.setFilePath("/files/" + fileName);
        }

        DiaryEntity diaryEntity = DiaryEntity.tosaveEntity(diaryDTO);
        diaryRepository.save(diaryEntity);
    }

    private void analyzeEmotion(DiaryDTO diaryDTO, String diaryText) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            String requestBody = objectMapper.writeValueAsString(Map.of("sentence", diaryText));
            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.exchange(flaskApiUrl, HttpMethod.POST, entity, String.class);
            JsonNode json = objectMapper.readTree(response.getBody());

            diaryDTO.setEmotionStatus(json.path("emotion_status").asText());
            diaryDTO.setEmotionResponse(json.path("emotion_response").asText());
            diaryDTO.setSongRecommendation(json.path("song_recommendation").asText());
            diaryDTO.setActionRecommendation(json.path("action_recommendation").asText());
            diaryDTO.setScore(json.path("score").asInt());
        } catch (Exception e) {
            // Flask API 연결 실패 시 기본값 설정 (앱이 터지지 않도록)
            diaryDTO.setEmotionStatus("분석 불가");
            diaryDTO.setEmotionResponse("감정 분석 서버에 연결할 수 없습니다.");
            diaryDTO.setSongRecommendation("");
            diaryDTO.setActionRecommendation("");
            diaryDTO.setScore(0);
        }
    }

    public DiaryDTO findByDate(LocalDate date, String studentId) {
        Optional<DiaryEntity> optionalDiaryEntity = diaryRepository.findByDateAndStudentId(date, studentId);
        return optionalDiaryEntity.map(DiaryDTO::toDiaryDTO).orElse(null);
    }
}
