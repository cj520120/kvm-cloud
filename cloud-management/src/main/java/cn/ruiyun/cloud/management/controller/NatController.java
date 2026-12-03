package cn.ruiyun.cloud.management.controller;

import cn.ruiyun.cloud.common.bean.Page;
import cn.ruiyun.cloud.common.bean.ResultUtil;
import cn.ruiyun.cloud.common.core.annotation.LoginRequire;
import cn.ruiyun.cloud.management.data.entity.NatEntity;
import cn.ruiyun.cloud.management.model.NatCreateRequest;
import cn.ruiyun.cloud.management.model.NatDestroyRequest;
import cn.ruiyun.cloud.management.model.NatModel;
import cn.ruiyun.cloud.management.servcie.NetworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author chenjun
 */
@LoginRequire
@RestController
public class NatController extends BaseController {
    @Autowired
    private NetworkService networkService;

    @GetMapping("/api/nat/search")
    public ResultUtil<Page<NatModel>> search(@RequestParam("componentId") long componentId, @RequestParam(value = "keyword", required = false) String keyword,
                                             @RequestParam("no") long no,
                                             @RequestParam("size") long size) {
        Page<NatEntity> page = networkService.searchComponentNat(keyword, componentId, no, size);
        Page<NatModel> pageModel = Page.convert(page, this.convertService::initNatModel);
        return ResultUtil.success(pageModel);
    }

    @PutMapping("/api/nat/create")
    public ResultUtil<NatModel> createNetworkComponentNat(@RequestBody NatCreateRequest request) {
        request.validate();
        NatEntity entity = this.globalLockCall(() -> networkService.createComponentNat(request.getComponentId(), request.getLocalPort(), request.getProtocol(), request.getRemoteIp(), request.getRemotePort()));
        return ResultUtil.success(convertService.initNatModel(entity));
    }

    @DeleteMapping("/api/nat/destroy")
    public ResultUtil<Void> destroyNetworkComponentNat(@RequestBody NatDestroyRequest request) {
        request.validate();
        this.globalLockCall(() -> networkService.deleteComponentNat(request.getNatId()));
        return ResultUtil.success();
    }
}
