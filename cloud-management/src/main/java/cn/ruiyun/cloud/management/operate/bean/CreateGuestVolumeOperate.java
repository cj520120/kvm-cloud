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
public class CreateGuestVolumeOperate extends CreateVolumeOperate {
    private long guestId;

    @Override
    public int getType() {
        return Constant.OperateType.CREATE_GUEST_VOLUME;
    }

    @Override
    public String getTaskId() {
        return "Guest-Vol-Create:" + guestId + ":" + this.getVolumeId();
    }
}
