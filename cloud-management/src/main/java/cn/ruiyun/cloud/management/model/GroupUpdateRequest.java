package cn.ruiyun.cloud.management.model;

import cn.ruiyun.cloud.common.error.CodeException;
import cn.ruiyun.cloud.common.util.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.StringUtils;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupUpdateRequest {
    private long groupId;
    private String groupName;

    public void validate() {
        if (groupId <= 0) {
            throw new CodeException(ErrorCode.PARAM_ERROR, "请输入有效的分组ID");
        }
        if (StringUtils.isEmpty(groupName)) {
            throw new CodeException(ErrorCode.PARAM_ERROR, "请输入分组名称");
        }
    }
}