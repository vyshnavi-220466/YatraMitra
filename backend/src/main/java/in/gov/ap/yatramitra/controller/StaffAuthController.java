package in.gov.ap.yatramitra.controller;

import in.gov.ap.yatramitra.model.StaffMember;
import in.gov.ap.yatramitra.repository.StaffMemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/staff")
public class StaffAuthController {

    private final StaffMemberRepository staffRepo;
    private final PasswordEncoder passwordEncoder;

    public StaffAuthController(StaffMemberRepository staffRepo, PasswordEncoder passwordEncoder) {
        this.staffRepo = staffRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, String> body) {
        String fullName = body.getOrDefault("fullName", "").trim();
        String phone = body.getOrDefault("phone", "").replaceAll("\\D", "");
        String staffRole = body.getOrDefault("staffRole", "Volunteer").trim();
        String pin = body.getOrDefault("pin", "").trim();

        if (fullName.length() < 2 || phone.length() != 10 || pin.length() < 4) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Valid name, 10-digit phone, and 4-digit PIN are required."));
        }
        if (staffRepo.existsByPhone(phone)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Phone number already registered."));
        }

        long nextSeq = 1001 + staffRepo.count();
        String regId = "YM-STAFF-" + nextSeq;

        StaffMember member = new StaffMember();
        member.setRegistrationId(regId);
        member.setFullName(fullName);
        member.setPhone(phone);
        member.setStaffRole(staffRole);
        member.setPinHash(passwordEncoder.encode(pin));
        staffRepo.save(member);

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "registrationId", regId,
                "fullName", fullName,
                "staffRole", staffRole));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String regId = body.getOrDefault("registrationId", "").trim();
        String pin = body.getOrDefault("pin", "").trim();

        Optional<StaffMember> found = staffRepo.findByRegistrationIdIgnoreCase(regId);
        if (found.isEmpty() || !passwordEncoder.matches(pin, found.get().getPinHash())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid Registration ID. Please check and try again."));
        }

        StaffMember m = found.get();
        return ResponseEntity.ok(Map.of(
                "registrationId", m.getRegistrationId(),
                "fullName", m.getFullName(),
                "staffRole", m.getStaffRole()));
    }
}
