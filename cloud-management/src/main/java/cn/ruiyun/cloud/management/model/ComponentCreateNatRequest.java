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
public class ComponentCreateNatRequest {
    private long networkId;

    public void validate() {
        if (networkId <= 0) {
            throw new CodeException(ErrorCode.PARAM_ERROR, "请输入有效的网络ID");
        }
    }
}