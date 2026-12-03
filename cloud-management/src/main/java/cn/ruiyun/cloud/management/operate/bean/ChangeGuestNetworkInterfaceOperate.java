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
public class ChangeGuestNetworkInterfaceOperate extends BaseOperateParam {
    private long guestNetworkId;
    private long guestId;
    private boolean attach;

    @Override
    public int getType() {
        return Constant.OperateType.CHANGE_GUEST_NETWORK_INTERFACE;
    }

    @Override
    public String getTaskId() {
        return "Vm-Nic:" + guestId + ":" + guestNetworkId + ":" + attach;
    }
}
