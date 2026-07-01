package cu.christianrvdv.SMR_BANDEC.domain.repository;

import cu.christianrvdv.SMR_BANDEC.domain.entity.AlertRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AlertRuleRepository extends JpaRepository<AlertRule, UUID> {
    List<AlertRule> findByEnabledTrue();
}