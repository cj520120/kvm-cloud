package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author chenjun
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ComponentDetailModel {
    private Long componentId;
    private Integer componentType;
    private String componentVip;
    private String basicComponentVip;
    private Long networkId;
    private Date createTime;
}
