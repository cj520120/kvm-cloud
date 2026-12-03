package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author chenjun
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GuestNetworkModel {
    private long guestNetworkId;
    private long guestId;
    private long networkId;
    private int deviceId;
    private String driveType;
    private String mac;
    private String ip;
}
