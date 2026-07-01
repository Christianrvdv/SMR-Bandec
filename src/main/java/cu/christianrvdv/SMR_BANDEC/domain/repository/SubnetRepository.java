package cu.christianrvdv.SMR_BANDEC.domain.repository;

import cu.christianrvdv.SMR_BANDEC.domain.entity.Subnet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface SubnetRepository extends JpaRepository<Subnet, UUID> {
    List<Subnet> findByEnabledTrue();
    List<Subnet> findByEnabled(Boolean enabled);
}