package cu.christianrvdv.SMR_BANDEC.listener;

import cu.christianrvdv.SMR_BANDEC.dto.RawPacketEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PacketEventListener {

    @Async("captureExecutor")
    @EventListener
    public void handleRawPacket(RawPacketEvent event) {
        if (event.getHttpMethod() != null) {
            log.info("HTTP {} {} from {}", event.getHttpMethod(), event.getHttpUrl(), event.getSrcIp());
        } else {
            log.info("{} {}:{} -> {}:{} [{}]",
                    event.getProtocol(), event.getSrcIp(), event.getSrcPort(),
                    event.getDstIp(), event.getDstPort(),
                    event.getTcpState() != null ? event.getTcpState() : "");
        }
    }
}