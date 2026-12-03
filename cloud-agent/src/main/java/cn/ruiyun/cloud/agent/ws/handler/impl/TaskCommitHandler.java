package cn.ruiyun.cloud.agent.ws.handler.impl;

import cn.ruiyun.cloud.agent.operate.OperateDispatch;
import cn.ruiyun.cloud.agent.ws.client.WsClient;
import cn.ruiyun.cloud.agent.ws.handler.PacketHandler;
import cn.ruiyun.cloud.common.socket.packet.WsMessage;
import cn.ruiyun.cloud.common.util.Constant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
@Slf4j
public class TaskCommitHandler implements PacketHandler {
    @Autowired
    private OperateDispatch dispatch;

    @Override
    public void process(WsClient wsClient, WsMessage<byte[]> wsMessage) {
        String json = new String(wsMessage.getData(), StandardCharsets.UTF_8);
        dispatch.dispatch(json);
    }

    @Override
    public long getCommand() {
        return Constant.SocketCommand.AGENT_TASK_SUBMIT;
    }
}
