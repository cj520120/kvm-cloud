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
public class MigrateVolumeOperate extends BaseOperateParam {
    private long sourceVolumeId;
    private long targetVolumeId;

    @Override
    public int getType() {
        return Constant.OperateType.MIGRATE_VOLUME;
    }

    @Override
    public String getTaskId() {
        return "Vol-Migrate:" + sourceVolumeId + ":" + targetVolumeId;
    }
}
