package Sentinel.com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "monitors")
@Data
public class Monitor{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
@NotBlank(message = "URL is Required")
    private String url;

    private String friendlyName;

    private Integer IntervalCheck=60;

    private LocalDateTime lastChecked;

    private boolean isUp = true;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User owner;


}