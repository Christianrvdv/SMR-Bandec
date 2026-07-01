package cu.christianrvdv.SMR_BANDEC.capture;

import cu.christianrvdv.SMR_BANDEC.domain.entity.Subnet;
import cu.christianrvdv.SMR_BANDEC.domain.repository.SubnetRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

@Service
@Slf4j
public class CaptureService {

    private final SubnetRepository subnetRepository;
    private final PacketDecoder decoder;
    private final ApplicationEventPublisher eventPublisher;
    private final Executor captureExecutor;
    private final Map<String, PcapCaptureAdapter> activeCaptures = new ConcurrentHashMap<>();

    public CaptureService(SubnetRepository subnetRepository, PacketDecoder decoder,
                          ApplicationEventPublisher eventPublisher, Executor captureExecutor) {
        this.subnetRepository = subnetRepository;
        this.decoder = decoder;
        this.eventPublisher = eventPublisher;
        this.captureExecutor = captureExecutor;
    }

    public void startCapture(Subnet subnet) {
        String key = subnet.getId().toString();
        if (activeCaptures.containsKey(key)) {
            log.warn("Capture already running for subnet {}", subnet.getCidr());
            return;
        }
        PcapCaptureAdapter adapter = new PcapCaptureAdapter(subnet, decoder, eventPublisher, this);
        activeCaptures.put(key, adapter);
        captureExecutor.execute(adapter);
        log.info("Started capture for subnet {} on {}", subnet.getCidr(), subnet.getInterfaceName());
    }

    public void stopCapture(String subnetId) {
        PcapCaptureAdapter adapter = activeCaptures.remove(subnetId);
        if (adapter != null) {
            adapter.stop();
            log.info("Stopped capture for subnet ID {}", subnetId);
        }
    }

    public void removeActiveCapture(String subnetId) {
        PcapCaptureAdapter removed = activeCaptures.remove(subnetId);
        if (removed != null) {
            log.debug("Removed capture from active map for subnet ID {}", subnetId);
        }
    }

    public void startAllEnabled() {
        subnetRepository.findByEnabledTrue().forEach(this::startCapture);
    }

    public void stopAll() {
        activeCaptures.keySet().forEach(this::stopCapture);
    }
}