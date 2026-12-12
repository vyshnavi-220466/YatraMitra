package in.gov.ap.yatramitra.repository;
import in.gov.ap.yatramitra.model.Ghat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GhatRepository extends JpaRepository<Ghat, Long> {
    List<Ghat> findByCrowdLevel(String crowdLevel);
}
