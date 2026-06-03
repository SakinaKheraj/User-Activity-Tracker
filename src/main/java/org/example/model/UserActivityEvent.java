package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserActivityEvent {
    private Long userId;
    private String username;
    private String eventType;
    private String pageName;
    private Long timestamp;
}
