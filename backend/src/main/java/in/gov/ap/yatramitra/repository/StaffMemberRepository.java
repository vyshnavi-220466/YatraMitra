package in.gov.ap.yatramitra.repository;

import in.gov.ap.yatramitra.model.StaffMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StaffMemberRepository extends JpaRepository<StaffMember, Long> {
    Optional<StaffMember> findByRegistrationIdIgnoreCase(String registrationId);
    boolean existsByPhone(String phone);
}
