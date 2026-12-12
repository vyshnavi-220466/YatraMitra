package in.gov.ap.yatramitra.repository;
import in.gov.ap.yatramitra.model.EmergencyRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmergencyRequestRepository extends JpaRepository<EmergencyRequest, Long> {}
