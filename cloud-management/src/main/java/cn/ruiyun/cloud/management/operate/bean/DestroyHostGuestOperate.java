package cn.ruiyun.cloud.management.operate.bean;

import cn.ruiyun.cloud.common.core.operate.BaseOperateParam;
import cn.ruiyun.cloud.common.util.Constant;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * @author chenjun
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class DestroyHostGuestOperate extends BaseOperateParam {
    private String name;
    private long hostId;

    @Override
    public int getType() {
        return Constant.OperateType.DESTROY_HOST_GUEST;
    }

    @Override
    public String getTaskId() {
        return "Host-Vm-Destroy:" + hostId + ":" + name;
    }
}
