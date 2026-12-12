package in.gov.ap.yatramitra.repository;
import in.gov.ap.yatramitra.model.Facility;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
    List<Facility> findByCategoryIgnoreCase(String category);
}
