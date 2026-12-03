package cn.ruiyun.cloud.management.websocket.listen.context;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ComponentContext implements ConnectContext {
    private long networkId;
    private long guestId;
    private long componentId;
    private long componentGuestId;
    private int status;
    private String sessionId;

}
