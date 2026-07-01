package cu.christianrvdv.SMR_BANDEC.domain.repository;

import cu.christianrvdv.SMR_BANDEC.domain.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeviceRepository extends JpaRepository<Device, UUID> {
    Optional<Device> findByMacAddressAndIpAddress(String mac, String ip);
    List<Device> findBySubnetId(UUID subnetId);
}