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
public class DestroyVxLanNetworkOperate extends BaseOperateParam {
    private long networkId;

    @Override
    public int getType() {
        return Constant.OperateType.DESTROY_VX_LAN_NETWORK;
    }
}
