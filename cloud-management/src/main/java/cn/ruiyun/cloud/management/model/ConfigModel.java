package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConfigModel {
    private long id;
    private String key;
    private Object value;
    private int allocateType;
    private long allocateId;
    private String description;
    private long valueType;
    private Object valueOptions;
    private boolean intern;
    private boolean defaultParam;
}
