package cu.christianrvdv.SMR_BANDEC.domain.repository;

import cu.christianrvdv.SMR_BANDEC.domain.entity.MaliciousIp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface MaliciousIpRepository extends JpaRepository<MaliciousIp, UUID> {
    Optional<MaliciousIp> findByIpAddress(String ipAddress);
}