package cu.christianrvdv.SMR_BANDEC.domain.entity;

import lombok.*;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "alerts", indexes = {
        @Index(columnList = "timestamp DESC"),
        @Index(columnList = "severity")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "alert_type", nullable = false, length = 50)
    private String alertType;

    @Column(nullable = false, length = 10)
    private String severity; // LOW, MEDIUM, HIGH, CRITICAL

    @Column(name = "source_ip", columnDefinition = "INET")
    private String sourceIp;

    @Column(name = "target_ip", columnDefinition = "INET")
    private String targetIp;

    @Column(columnDefinition = "JSONB")
    private String details; // JSON string

    @Column(nullable = false)
    @Builder.Default
    private Boolean acknowledged = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rule_id")
    private AlertRule rule;
}