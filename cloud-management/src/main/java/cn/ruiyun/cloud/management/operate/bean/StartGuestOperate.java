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
public class StartGuestOperate extends BaseOperateParam {
    private long guestId;
    private long hostId;

    @Override
    public int getType() {
        return Constant.OperateType.START_GUEST;
    }

    @Override
    public String getTaskId() {
        return "Vm-Start:" + guestId + ":" + hostId;
    }
}
