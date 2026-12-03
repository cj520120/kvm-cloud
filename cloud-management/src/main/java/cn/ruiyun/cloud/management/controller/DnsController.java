package cn.ruiyun.cloud.management.controller;

import cn.ruiyun.cloud.common.bean.Page;
import cn.ruiyun.cloud.common.bean.ResultUtil;
import cn.ruiyun.cloud.common.core.annotation.LoginRequire;
import cn.ruiyun.cloud.management.data.entity.DnsEntity;
import cn.ruiyun.cloud.management.model.DnsCreateRequest;
import cn.ruiyun.cloud.management.model.DnsDestroyRequest;
import cn.ruiyun.cloud.management.model.DnsModel;
import cn.ruiyun.cloud.management.servcie.DnsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author chenjun
 */
@RestController
public class DnsController extends BaseController {
    @Autowired
    private DnsService dnsService;


    @LoginRequire
    @GetMapping("/api/dns/list")
    public ResultUtil<List<DnsModel>> listDnsByNetworkId(@RequestParam("networkId") long networkId) {

        List<DnsEntity> list = this.dnsService.listDnsByNetworkId(networkId);
        List<DnsModel> modelList = list.stream().map(this.convertService::initDnsModel).collect(Collectors.toList());
        return ResultUtil.success(modelList);

    }

    @LoginRequire
    @GetMapping("/api/dns/search")
    public ResultUtil<Page<DnsModel>> search(@RequestParam("networkId") long networkId,
                                             @RequestParam(value = "keyword", required = false) String keyword,
                                             @RequestParam("no") long no,
                                             @RequestParam("size") long size) {
        Page<DnsEntity> page = this.dnsService.search(networkId, keyword, no, size);
        Page<DnsModel> pageModel = Page.convert(page, this.convertService::initDnsModel);
        return ResultUtil.success(pageModel);
    }


    @LoginRequire
    @PutMapping("/api/dns/create")
    public ResultUtil<DnsModel> createDns(@RequestBody DnsCreateRequest request) {
        request.validate();
        DnsEntity entity = this.globalLockCall(() -> this.dnsService.createDns(request.getNetworkId(), request.getDomain(), request.getIp()));
        DnsModel model = this.convertService.initDnsModel(entity);
        return ResultUtil.success(model);
    }


    @LoginRequire
    @DeleteMapping("/api/dns/destroy")
    public ResultUtil<Void> destroyDns(@RequestBody DnsDestroyRequest request) {
        request.validate();
        this.globalLockCall(() -> this.dnsService.deleteDns(request.getDnsId()));
        return ResultUtil.success();
    }


}
