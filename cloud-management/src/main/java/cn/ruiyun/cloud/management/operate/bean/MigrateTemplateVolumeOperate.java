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
public class MigrateTemplateVolumeOperate extends BaseOperateParam {
    private long sourceTemplateVolumeId;
    private long targetTemplateVolumeId;

    @Override
    public int getType() {
        return Constant.OperateType.MIGRATE_TEMPLATE_VOLUME;
    }

    @Override
    public String getTaskId() {
        return "Template-Vol-Migrate:" + sourceTemplateVolumeId + ":" + targetTemplateVolumeId;
    }
}
