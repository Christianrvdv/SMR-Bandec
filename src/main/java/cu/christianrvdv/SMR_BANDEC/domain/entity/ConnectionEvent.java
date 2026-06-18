package cu.christianrvdv.SMR_BANDEC.domain.entity;

import lombok.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "connection_events", indexes = {
        @Index(columnList = "timestamp DESC, src_ip, dst_ip")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConnectionEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "src_ip", nullable = false, columnDefinition = "INET")
    private String srcIp;

    @Column(name = "src_port", nullable = false)
    private Integer srcPort;

    @Column(name = "dst_ip", nullable = false, columnDefinition = "INET")
    private String dstIp;

    @Column(name = "dst_port", nullable = false)
    private Integer dstPort;

    @Column(nullable = false, length = 3)
    private String protocol; // TCP or UDP

    @Column(name = "tcp_state", length = 20)
    private String tcpState;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subnet_id")
    private Subnet subnet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "device_id")
    private Device device;
}