package Sentinel.com.example.demo.dto;

import lombok.Data;

@Data
public class MonitorDTO {
    private String url;
    private String friendlyName;
    private Long userId;
}
