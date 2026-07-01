package cu.christianrvdv.SMR_BANDEC.capture;

import cu.christianrvdv.SMR_BANDEC.domain.entity.Subnet;
import cu.christianrvdv.SMR_BANDEC.dto.RawPacketEvent;
import lombok.extern.slf4j.Slf4j;
import org.pcap4j.core.*;
import org.springframework.context.ApplicationEventPublisher;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Slf4j
public class PcapCaptureAdapter implements Runnable {

    private final Subnet subnet;
    private final PacketDecoder decoder;
    private final ApplicationEventPublisher eventPublisher;
    private final CaptureService captureService;
    private volatile boolean running = true;
    private PcapHandle handle;

    public PcapCaptureAdapter(Subnet subnet, PacketDecoder decoder,
                              ApplicationEventPublisher eventPublisher,
                              CaptureService captureService) {
        this.subnet = subnet;
        this.decoder = decoder;
        this.eventPublisher = eventPublisher;
        this.captureService = captureService;
    }

    @Override
    public void run() {
        String subnetId = subnet.getId().toString();
        try {
            PcapNetworkInterface nif = Pcaps.getDevByName(subnet.getInterfaceName());
            if (nif == null) {
                log.error("Interface not found: {}", subnet.getInterfaceName());
                return;
            }

            handle = nif.openLive(65536, PromiscuousMode.PROMISCUOUS, 10);

            // Filtro BPF
            try {
                handle.setFilter("ip and (tcp or udp)", BpfProgram.BpfCompileMode.OPTIMIZE);
                log.info("BPF filter applied on {}", subnet.getInterfaceName());
            } catch (PcapNativeException e) {
                log.warn("Could not set BPF filter: {}", e.getMessage());
            }

            log.info("Starting capture loop for {}", subnet.getCidr());

            while (running) {
                try {
                    // Timeout de 500ms
                    PcapPacket packet = handle.getNextPacketEx(500, TimeUnit.MILLISECONDS);
                    if (packet != null) {
                        RawPacketEvent event = decoder.decode(packet,
                                subnet.getCidr(), subnet.getInterfaceName());
                        eventPublisher.publishEvent(event);
                    }
                } catch (TimeoutException e) {
                    // Timeout esperado, seguir
                } catch (PcapNativeException e) {
                    log.debug("PcapNativeException (handle cerrado?): {}", e.getMessage());
                    break;
                } catch (Exception e) {
                    log.error("Error processing packet: {}", e.getMessage(), e);
                }
            }

        } catch (Exception e) {
            log.error("Fatal error on capture for {}: {}", subnet.getInterfaceName(), e.getMessage(), e);
        } finally {
            if (handle != null && handle.isOpen()) {
                try {
                    handle.close();
                } catch (Exception e) {
                    log.warn("Error closing handle: {}", e.getMessage());
                }
            }
            captureService.removeActiveCapture(subnetId);
            log.info("Capture stopped and cleaned for subnet {}", subnet.getCidr());
        }
    }

    public void stop() {
        running = false;
        if (handle != null) {
            try {
                handle.breakLoop();
            } catch (Exception ignored) {}
        }
    }
}