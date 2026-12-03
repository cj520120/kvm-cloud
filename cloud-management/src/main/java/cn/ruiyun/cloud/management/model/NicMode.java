package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NicMode {
    private long id;
    private String mac;
    private String ip;
    private long allocateId;
    private int allocateType;
    private String allocateDescription;
}
