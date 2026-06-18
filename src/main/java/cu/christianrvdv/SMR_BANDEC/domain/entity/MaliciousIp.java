package cu.christianrvdv.SMR_BANDEC.domain.entity;

import lombok.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "malicious_ips")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaliciousIp {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "ip_address", nullable = false, unique = true, columnDefinition = "INET")
    private String ipAddress;

    @Column(name = "threat_category", length = 50)
    private String threatCategory;

    @Column(name = "added_at", nullable = false, updatable = false)
    private LocalDateTime addedAt;

    @PrePersist
    protected void onCreate() {
        addedAt = LocalDateTime.now();
    }
}