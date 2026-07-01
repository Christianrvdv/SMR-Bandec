package cu.christianrvdv.SMR_BANDEC.domain.repository;

import cu.christianrvdv.SMR_BANDEC.domain.entity.HttpEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.UUID;

public interface HttpEventRepository extends JpaRepository<HttpEvent, UUID>,
        JpaSpecificationExecutor<HttpEvent> {
}