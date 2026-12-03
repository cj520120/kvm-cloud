package cn.ruiyun.cloud.common.socket.packet.data.host;

import cn.ruiyun.cloud.common.socket.packet.data.BaseJsonData;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.nio.ByteBuffer;

@EqualsAndHashCode(callSuper = true)
@Data
public class VncConnect extends BaseJsonData {
    private String name;
    private String id;
    private long hostId;

    public static VncConnect fromBytes(byte[] bytes) {
        return fromBytes(bytes, VncConnect.class);
    }

    public static VncConnect fromBuffer(ByteBuffer byteBuffer) {
        return fromBuffer(byteBuffer, VncConnect.class);
    }
}
