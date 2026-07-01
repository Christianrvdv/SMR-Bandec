package cu.christianrvdv.SMR_BANDEC.capture;

import cu.christianrvdv.SMR_BANDEC.dto.RawPacketEvent;
import org.pcap4j.core.*;
import org.pcap4j.packet.*;
import org.springframework.stereotype.Component;
import org.pcap4j.core.PcapPacket;
import org.pcap4j.packet.IpPacket;
import org.pcap4j.packet.TcpPacket;
import org.pcap4j.packet.UdpPacket;

@Component
public class PacketDecoder {

    public RawPacketEvent decode(PcapPacket packet, String subnetCidr, String interfaceName) {
        RawPacketEvent.RawPacketEventBuilder builder = RawPacketEvent.builder()
                .timestamp(packet.getTimestamp())
                .subnetCidr(subnetCidr)
                .interfaceName(interfaceName);

        IpPacket ipPacket = packet.get(IpPacket.class);
        if (ipPacket != null) {
            builder.srcIp(ipPacket.getHeader().getSrcAddr().getHostAddress())
                    .dstIp(ipPacket.getHeader().getDstAddr().getHostAddress());

            TcpPacket tcpPacket = packet.get(TcpPacket.class);
            UdpPacket udpPacket = packet.get(UdpPacket.class);

            if (tcpPacket != null) {
                builder.protocol("TCP")
                        .srcPort(tcpPacket.getHeader().getSrcPort().valueAsInt())
                        .dstPort(tcpPacket.getHeader().getDstPort().valueAsInt())
                        .tcpState(mapTcpFlagsToState(tcpPacket.getHeader()));
                extractHttp(packet, builder);
            } else if (udpPacket != null) {
                builder.protocol("UDP")
                        .srcPort(udpPacket.getHeader().getSrcPort().valueAsInt())
                        .dstPort(udpPacket.getHeader().getDstPort().valueAsInt());
            }
        }
        return builder.build();
    }

    private void extractHttp(PcapPacket packet, RawPacketEvent.RawPacketEventBuilder builder) {
        // (mismo código que te di anteriormente)
        // Detección de métodos HTTP y cabeceras Host, User-Agent, Referer
    }

    private String mapTcpFlagsToState(TcpPacket.TcpHeader header) {
        // (mismo código de antes)
    }
}