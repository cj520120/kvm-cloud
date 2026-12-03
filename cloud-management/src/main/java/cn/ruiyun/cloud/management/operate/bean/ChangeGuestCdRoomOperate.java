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
public class ChangeGuestCdRoomOperate extends BaseOperateParam {
    private long guestId;
    private long cdRoom;


    @Override
    public int getType() {
        return Constant.OperateType.CHANGE_GUEST_CD_ROOM;
    }

    @Override
    public String getTaskId() {
        return "Vm-Cd:" + guestId + ":" + cdRoom;
    }
}
