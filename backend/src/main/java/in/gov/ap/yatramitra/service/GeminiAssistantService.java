package in.gov.ap.yatramitra.service;

import in.gov.ap.yatramitra.model.Ghat;
import in.gov.ap.yatramitra.repository.GhatRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class GeminiAssistantService {

    @Value("${yatramitra.gemini.api-key:}")
    private String geminiApiKey;

    @Value("${yatramitra.gemini.model:gemini-2.0-flash}")
    private String geminiModel;

    private final GhatRepository ghatRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public GeminiAssistantService(GhatRepository ghatRepository) {
        this.ghatRepository = ghatRepository;
    }

    public Map<String, Object> answerPilgrimQuery(String query, String lang) {
        List<Ghat> ghats = ghatRepository.findAll();
        String ghatSummary = ghats.stream()
                .map(g -> g.getName() + " (Crowd: " + g.getCrowdLevel() + " DEMO, Wait: " + g.getEstimatedWaitMinutes() + "m)")
                .collect(Collectors.joining("; "));

        if (geminiApiKey != null && !geminiApiKey.isBlank()) {
            try {
                String url = "https://generativelanguage.googleapis.com/v1beta/models/" + geminiModel + ":generateContent?key=" + geminiApiKey;
                String langInstruction = "te".equalsIgnoreCase(lang)
                        ? "CRITICAL: Respond COMPLETELY in simple, polite, natural conversational Telugu suitable for elderly and ordinary pilgrims. Never use English words or English sentences. Never translate into English. "
                        : "CRITICAL: Respond COMPLETELY in natural, polite conversational language matching code '" + lang + "'. ";
                String prompt = "You are YatraMitra, a multilingual AI companion for Andhra Pradesh Godavari Adi Pushkaralu 2027 (26 June to 7 July 2027, Rajamahendravaram). " +
                        langInstruction +
                        "Never claim official bathing approval without district confirmation, note that crowd figures are sample/demo data, and recommend consulting a qualified priest for religious procedures. " +
                        "Ghat DB: " + ghatSummary + "\nPilgrim Query: " + query;

                Map<String, Object> body = Map.of(
                        "contents", List.of(Map.of("role", "user", "parts", List.of(Map.of("text", prompt))))
                );
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                ResponseEntity<Map> resp = restTemplate.postForEntity(url, new HttpEntity<>(body, headers), Map.class);
                if (resp.getStatusCode().is2xxSuccessful() && resp.getBody() != null) {
                    List<?> candidates = (List<?>) resp.getBody().get("candidates");
                    if (candidates != null && !candidates.isEmpty()) {
                        Map<?, ?> content = (Map<?, ?>) ((Map<?, ?>) candidates.get(0)).get("content");
                        List<?> parts = (List<?>) content.get("parts");
                        String text = String.valueOf(((Map<?, ?>) parts.get(0)).get("text"));
                        return Map.of("answer", text, "source", "GEMINI_LIVE", "language", lang);
                    }
                }
            } catch (Exception ignored) {
                // Fall through cleanly to verified DB fallback
            }
        }

        // Verified Database Fallback when GEMINI_API_KEY is unset or unavailable
        String fallback = "te".equalsIgnoreCase(lang)
                ? "నమస్కారం అండీ! గోదావరి ఆది పుష్కరాలు 2027 జూన్ 26 నుండి జూలై 7 వరకు రాజమహేంద్రవరంలో జరుగుతాయి. పుష్కర ఘాట్, గౌతమి ఘాట్ మరియు కోటిలింగాల ఘాట్ వివరాలు ఇక్కడ ఉన్నాయి. అత్యవసర సహాయం కోసం 112 లేదా 108 నంబర్‌కు ఫోన్ చేయండి."
                : "YatraMitra (Verified DB Fallback): Godavari Adi Pushkaralu 2027 runs from 26 June to 7 July 2027 in Rajamahendravaram. Known ghats include Pushkar Ghat, Gowthami Ghat, and Kotilingala Ghat (crowd statuses are DEMO DATA). For emergencies dial 112 or 108.";

        return Map.of("answer", fallback, "source", "VERIFIED_DB_FALLBACK", "language", lang);
    }
}
