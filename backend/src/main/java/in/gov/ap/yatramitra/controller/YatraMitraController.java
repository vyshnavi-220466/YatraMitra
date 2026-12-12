package in.gov.ap.yatramitra.controller;

import in.gov.ap.yatramitra.dto.AssistantQueryRequest;
import in.gov.ap.yatramitra.dto.CrowdUpdateRequest;
import in.gov.ap.yatramitra.model.*;
import in.gov.ap.yatramitra.repository.*;
import in.gov.ap.yatramitra.service.GeminiAssistantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class YatraMitraController {

    private final GhatRepository ghatRepo;
    private final FacilityRepository facilityRepo;
    private final EmergencyRequestRepository emergencyRepo;
    private final LostAndFoundRepository lostFoundRepo;
    private final GeminiAssistantService assistantService;

    public YatraMitraController(GhatRepository ghatRepo,
                                FacilityRepository facilityRepo,
                                EmergencyRequestRepository emergencyRepo,
                                LostAndFoundRepository lostFoundRepo,
                                GeminiAssistantService assistantService) {
        this.ghatRepo = ghatRepo;
        this.facilityRepo = facilityRepo;
        this.emergencyRepo = emergencyRepo;
        this.lostFoundRepo = lostFoundRepo;
        this.assistantService = assistantService;
    }

    @PostMapping("/assistant/query")
    public ResponseEntity<Map<String, Object>> askAssistant(@Valid @RequestBody AssistantQueryRequest req) {
        return ResponseEntity.ok(assistantService.answerPilgrimQuery(req.getQuery(), req.getLanguage()));
    }

    @GetMapping("/ghats")
    public List<Ghat> listGhats() {
        return ghatRepo.findAll();
    }

    @PatchMapping("/admin/ghats/{id}/crowd")
    public ResponseEntity<Ghat> updateCrowd(@PathVariable Long id, @Valid @RequestBody CrowdUpdateRequest req) {
        return ghatRepo.findById(id).map(g -> {
            g.setCrowdLevel(req.getCrowdLevel().toUpperCase());
            g.setEstimatedWaitMinutes(req.getEstimatedWaitMinutes());
            g.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(ghatRepo.save(g));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/facilities")
    public List<Facility> listFacilities(@RequestParam(required = false) String category) {
        if (category != null && !category.isBlank()) {
            return facilityRepo.findByCategoryIgnoreCase(category);
        }
        return facilityRepo.findAll();
    }

    @PostMapping("/emergencies")
    public ResponseEntity<EmergencyRequest> createEmergency(@Valid @RequestBody EmergencyRequest req) {
        req.setStatus("OPEN");
        req.setCreatedAt(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(emergencyRepo.save(req));
    }

    @GetMapping("/admin/emergencies")
    public List<EmergencyRequest> listEmergencies() {
        return emergencyRepo.findAll();
    }

    @PatchMapping("/admin/emergencies/{id}/status")
    public ResponseEntity<EmergencyRequest> updateEmergencyStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return emergencyRepo.findById(id).map(e -> {
            e.setStatus(body.getOrDefault("status", "IN_PROGRESS"));
            return ResponseEntity.ok(emergencyRepo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/lost-found")
    public ResponseEntity<LostAndFoundReport> createLostFound(@Valid @RequestBody LostAndFoundReport report) {
        report.setStatus("REPORTED");
        report.setCreatedAt(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(lostFoundRepo.save(report));
    }

    @GetMapping("/admin/lost-found")
    public List<LostAndFoundReport> listLostFound() {
        return lostFoundRepo.findAll();
    }
}
