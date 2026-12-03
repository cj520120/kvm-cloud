package cn.ruiyun.cloud.management.websocket.listen.server;

import cn.ruiyun.cloud.common.socket.packet.WsMessage;
import cn.ruiyun.cloud.common.socket.packet.data.base.MapData;
import cn.ruiyun.cloud.management.websocket.common.SocketType;
import cn.ruiyun.cloud.management.websocket.listen.client.Client;
import cn.ruiyun.cloud.management.websocket.listen.client.JsonSocket;
import cn.ruiyun.cloud.management.websocket.listen.codec.JsonCodecHandler;
import com.google.gson.reflect.TypeToken;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;

/**
 * @author chenjun
 */
@Slf4j
@Component
@ServerEndpoint(value = "/api/ws/")
public class WebListen extends AbstractWsService<WsMessage<MapData>, String> {

    public WebListen() {
        super((client) -> new JsonCodecHandler<>(client, new TypeToken<WsMessage<MapData>>() {
        }.getType()));
    }


    @Override
    protected Client createWebSocket(Session session) {
        return new JsonSocket(session, SocketType.WEB_SOCKET);
    }

    @Override
    protected long getSocketType() {
        return SocketType.WEB_SOCKET;
    }

    @Override
    protected long getTimeoutSeconds() {
        return 30;
    }
}
