package Sentinel.com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "heartBeat")
@Data
@NoArgsConstructor
public class HeartBeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timestamp;
    private boolean status;
    private Long responseTimeMillis;

    @ManyToOne
    private Monitor monitor;

    public HeartBeat(Monitor monitor, boolean status, Long responseTimeMillis) {
        this.monitor = monitor;
        this.status = status;
        this.responseTimeMillis = responseTimeMillis;
        this.timestamp = LocalDateTime.now();

    }
}
