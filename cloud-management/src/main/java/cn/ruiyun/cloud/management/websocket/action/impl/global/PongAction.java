package cn.ruiyun.cloud.management.websocket.action.impl.global;

import cn.ruiyun.cloud.common.socket.packet.WsMessage;
import cn.ruiyun.cloud.common.util.Constant;
import cn.ruiyun.cloud.management.websocket.action.WsAction;
import cn.ruiyun.cloud.management.websocket.listen.client.Client;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class PongAction implements WsAction<Object> {
    @Override
    public void doAction(Client webSocket, WsMessage<Object> msg) throws IOException {

    }

    @Override
    public long getCommand() {
        return Constant.SocketCommand.PONG;
    }
}
