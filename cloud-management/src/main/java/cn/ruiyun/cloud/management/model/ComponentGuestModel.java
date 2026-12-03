package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * @author chenjun
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ComponentGuestModel {
    private long componentId;
    private int componentType;
    private String componentVip;
    private String basicComponentVip;
}
