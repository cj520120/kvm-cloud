package cn.ruiyun.cloud.management.operate.impl.cloud.impl.component.impl.route;

import cn.ruiyun.cloud.common.util.Constant;
import cn.ruiyun.cloud.management.data.entity.ComponentEntity;
import cn.ruiyun.cloud.management.data.entity.ComponentGuestEntity;
import cn.ruiyun.cloud.management.data.entity.GuestEntity;
import cn.ruiyun.cloud.management.data.entity.NetworkEntity;
import cn.ruiyun.cloud.management.operate.impl.cloud.bean.CloudConfig;
import cn.ruiyun.cloud.management.operate.impl.cloud.impl.component.impl.BaseInitialization;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class RouteFinishInitialization extends BaseInitialization {
    @Override
    public boolean isSupport(int componentType) {
        return Objects.equals(componentType, Constant.ComponentType.ROUTE);
    }

    @Override
    public void initialize(CloudConfig config, GuestEntity guest, NetworkEntity network, ComponentEntity component, ComponentGuestEntity componentGuest) {
        config.appendRuncmd(String.format("iptables -A INPUT -p tcp --dport 80 -s %s/%s -j ACCEPT", network.getSubnet(), network.getMask()));
        config.appendRuncmd("iptables -A INPUT -p tcp --dport 80 -j DROP");
        config.appendRuncmd(String.format("iptables -t nat -A PREROUTING -d 169.254.169.254 -p tcp --dport 80 -j DNAT --to-destination %s:80",guest.getGuestIp()));
        config.appendRuncmd(String.format("iptables -t nat -A OUTPUT -d 169.254.169.254 -p tcp --dport 80 -j DNAT --to-destination %s:80",guest.getGuestIp()));
        config.appendRuncmd(String.format("iptables -t nat -A PREROUTING -d 169.254.169.254 -p icmp --icmp-type echo-request -j DNAT --to-destination %s",guest.getGuestIp()));
        config.appendRuncmd(String.format("iptables -t nat -A OUTPUT -d 169.254.169.254 -p icmp --icmp-type echo-request -j DNAT --to-destination %s",guest.getGuestIp()));
    }

    @Override
    public int getOrder() {
        return 100;
    }
}
