package cu.christianrvdv.SMR_BANDEC.domain.repository;

import cu.christianrvdv.SMR_BANDEC.domain.entity.ConnectionEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.UUID;

public interface ConnectionEventRepository extends JpaRepository<ConnectionEvent, UUID>,
        JpaSpecificationExecutor<ConnectionEvent> {
}