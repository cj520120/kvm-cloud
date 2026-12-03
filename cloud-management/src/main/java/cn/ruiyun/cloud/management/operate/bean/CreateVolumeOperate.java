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
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CreateVolumeOperate extends BaseOperateParam {
    private long volumeId;
    private long templateId;

    @Override
    public int getType() {
        return Constant.OperateType.CREATE_VOLUME;
    }

    @Override
    public String getTaskId() {
        return "Vol-Create:" + volumeId;
    }
}
