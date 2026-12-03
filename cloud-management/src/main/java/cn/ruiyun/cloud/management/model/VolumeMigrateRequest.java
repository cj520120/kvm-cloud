package cn.ruiyun.cloud.management.model;

import cn.ruiyun.cloud.common.error.CodeException;
import cn.ruiyun.cloud.common.util.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VolumeMigrateRequest {
    private long sourceVolumeId;
    private long storageId;

    public void validate() {
        if (sourceVolumeId <= 0) {
            throw new CodeException(ErrorCode.PARAM_ERROR, "请输入有效的源磁盘ID");
        }
        if (storageId <= 0) {
            throw new CodeException(ErrorCode.PARAM_ERROR, "请选择存储池");
        }
    }
}