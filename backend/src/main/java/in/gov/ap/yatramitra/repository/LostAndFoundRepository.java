package in.gov.ap.yatramitra.repository;
import in.gov.ap.yatramitra.model.LostAndFoundReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LostAndFoundRepository extends JpaRepository<LostAndFoundReport, Long> {}
