package cn.ruiyun.cloud.management.operate.bean;

import cn.ruiyun.cloud.common.util.Constant;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * @author chenjun
 */
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CreateGuestOperate extends CreateVolumeOperate {
    private long guestId;
    private long hostId;
    private boolean start;

    @Override
    public int getType() {
        return Constant.OperateType.CREATE_GUEST;
    }

    @Override
    public String getTaskId() {
        return "Vm-Create:" + guestId;
    }
}
