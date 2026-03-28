package com.wxaccounting.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserDTO {
    private Long id;
    private String avatarUrl;
    private String nickName;
    private LocalDateTime registerTime;
}
