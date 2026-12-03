package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author chenjun
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NatModel {
    private long natId;
    private long componentId;
    private String protocol;
    private long localPort;
    private String remoteIp;
    private long remotePort;

}
