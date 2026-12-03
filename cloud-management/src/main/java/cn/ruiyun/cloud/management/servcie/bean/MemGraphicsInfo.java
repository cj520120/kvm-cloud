package cn.ruiyun.cloud.management.servcie.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemGraphicsInfo {
    private long guestId;
    private String guestName;
    private String protocol;
    private long hostId;
    private String password;
}
