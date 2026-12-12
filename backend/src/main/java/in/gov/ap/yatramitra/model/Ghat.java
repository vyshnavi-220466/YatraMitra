package in.gov.ap.yatramitra.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ghats")
public class Ghat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    private Double latitude;
    private Double longitude;

    @Column(name = "bathing_access_status", nullable = false)
    private String bathingAccessStatus = "PENDING_OFFICIAL_CONFIRMATION_DEMO";

    @Column(name = "crowd_level", nullable = false)
    private String crowdLevel = "LOW";

    @Column(name = "estimated_wait_minutes")
    private Integer estimatedWaitMinutes = 5;

    @Column(name = "medical_camp_info")
    private String medicalCampInfo;

    @Column(name = "accessibility_info", length = 500)
    private String accessibilityInfo;

    @Column(name = "facilities_csv", length = 500)
    private String facilitiesCsv;

    @Column(name = "is_demo_data", nullable = false)
    private Boolean isDemoData = true;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public String getBathingAccessStatus() { return bathingAccessStatus; }
    public void setBathingAccessStatus(String bathingAccessStatus) { this.bathingAccessStatus = bathingAccessStatus; }
    public String getCrowdLevel() { return crowdLevel; }
    public void setCrowdLevel(String crowdLevel) { this.crowdLevel = crowdLevel; }
    public Integer getEstimatedWaitMinutes() { return estimatedWaitMinutes; }
    public void setEstimatedWaitMinutes(Integer estimatedWaitMinutes) { this.estimatedWaitMinutes = estimatedWaitMinutes; }
    public String getMedicalCampInfo() { return medicalCampInfo; }
    public void setMedicalCampInfo(String medicalCampInfo) { this.medicalCampInfo = medicalCampInfo; }
    public String getAccessibilityInfo() { return accessibilityInfo; }
    public void setAccessibilityInfo(String accessibilityInfo) { this.accessibilityInfo = accessibilityInfo; }
    public String getFacilitiesCsv() { return facilitiesCsv; }
    public void setFacilitiesCsv(String facilitiesCsv) { this.facilitiesCsv = facilitiesCsv; }
    public Boolean getIsDemoData() { return isDemoData; }
    public void setIsDemoData(Boolean isDemoData) { this.isDemoData = isDemoData; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
