package cn.ruiyun.cloud.management.servcie;

import cn.ruiyun.cloud.common.bean.Page;
import cn.ruiyun.cloud.common.error.CodeException;
import cn.ruiyun.cloud.common.util.Constant;
import cn.ruiyun.cloud.common.util.ErrorCode;
import cn.ruiyun.cloud.management.data.dao.DnsDao;
import cn.ruiyun.cloud.management.data.entity.DnsEntity;
import cn.ruiyun.cloud.management.data.entity.NetworkEntity;
import cn.ruiyun.cloud.management.model.DnsModel;
import cn.ruiyun.cloud.management.util.NotifyContextHolderUtil;
import cn.ruiyun.cloud.management.websocket.message.NotifyData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author chenjun
 */
@Service
public class DnsService extends AbstractService {
    @Autowired
    private DnsDao dnsDao;

    public List<DnsEntity> listDnsByNetworkId(long networkId) {
        List<DnsEntity> entityList = this.dnsDao.listByNetworkId(networkId);
        return entityList;
    }

    public Page<DnsEntity> search(long networkId, String keyword, long no, long size) {

        Page<DnsEntity> page = this.dnsDao.search(networkId, keyword, no, size);
        return page;
    }

    public List<DnsEntity> listLocalNetworkDns(long networkId) {
        NetworkEntity network = networkDao.findById(networkId);
        if (network == null) {
            return new ArrayList<>();
        }
        return this.dnsDao.listByNetworkId(networkId);
    }

    public void deleteDns(long dnsId) {
        DnsEntity entity = this.dnsDao.findById(dnsId);
        if (entity != null) {
            this.dnsDao.deleteById(dnsId);
            NotifyContextHolderUtil.append(NotifyData.<List<DnsModel>>builder().id(entity.getNetworkId()).type(Constant.NotifyType.UPDATE_COMPONENT_DNS).build());
        }
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(dnsId).type(Constant.NotifyType.UPDATE_DNS).build());

    }

    public DnsEntity createDns(long networkId, String domain, String ip) {
        DnsEntity entity = DnsEntity.builder().dnsIp(ip).dnsDomain(domain).networkId(networkId).createTime(new Date()).build();
        dnsDao.insert(entity);
        NotifyContextHolderUtil.append(NotifyData.<List<DnsModel>>builder().id(networkId).type(Constant.NotifyType.UPDATE_COMPONENT_DNS).build());
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(entity.getDnsId()).type(Constant.NotifyType.UPDATE_DNS).build());
        return entity;
    }

    public DnsEntity getDnsInfo(long dnsId) {
        DnsEntity entity = this.dnsDao.findById(dnsId);
        if (entity == null) {
            throw new CodeException(ErrorCode.DNS_NOT_FOUND, "dns不存在");
        }
        return entity;
    }


}
