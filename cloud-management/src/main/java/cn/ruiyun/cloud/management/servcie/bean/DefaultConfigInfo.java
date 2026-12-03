package cn.ruiyun.cloud.management.servcie.bean;

import cn.ruiyun.cloud.management.servcie.convert.ConfigConvert;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DefaultConfigInfo<T> {
    private String key;
    private T value;
    private String description;
    private int allocateType;
    private long allocateId;
    private long valueType;
    private Object valueOptions;
    private boolean intern;
    private ConfigConvert<T> convert;
}
