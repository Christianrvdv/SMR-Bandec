package cu.christianrvdv.SMR_BANDEC.domain.entity;

import lombok.*;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "http_events", indexes = {
        @Index(columnList = "timestamp DESC, src_ip"),
        @Index(columnList = "host")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HttpEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "src_ip", nullable = false, columnDefinition = "INET")
    private String srcIp;

    @Column(length = 7)
    private String method;

    @Column(columnDefinition = "TEXT")
    private String url;

    @Column(length = 255)
    private String host;

    @Column(name = "user_agent", columnDefinition = "TEXT")
    private String userAgent;

    @Column(columnDefinition = "TEXT")
    private String referer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subnet_id")
    private Subnet subnet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "device_id")
    private Device device;
}