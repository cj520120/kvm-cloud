package cn.ruiyun.cloud.management.servcie;

import cn.ruiyun.cloud.common.bean.Page;
import cn.ruiyun.cloud.common.core.operate.BaseOperateParam;
import cn.ruiyun.cloud.common.error.CodeException;
import cn.ruiyun.cloud.common.util.Constant;
import cn.ruiyun.cloud.common.util.ErrorCode;
import cn.ruiyun.cloud.management.data.entity.GuestEntity;
import cn.ruiyun.cloud.management.data.entity.StorageEntity;
import cn.ruiyun.cloud.management.data.entity.VolumeEntity;
import cn.ruiyun.cloud.management.operate.bean.*;
import cn.ruiyun.cloud.management.operate.bean.*;
import cn.ruiyun.cloud.management.servcie.bean.CloneInfo;
import cn.ruiyun.cloud.management.servcie.bean.MigrateVolumeInfo;
import cn.ruiyun.cloud.management.util.ConfigKey;
import cn.ruiyun.cloud.management.util.DiskSerialUtil;
import cn.ruiyun.cloud.management.util.NameUtil;
import cn.ruiyun.cloud.management.util.NotifyContextHolderUtil;
import cn.ruiyun.cloud.management.websocket.message.NotifyData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author chenjun
 */
@Service
public class VolumeService extends AbstractService {

    @Autowired
    private AllocateService allocateService;
    @Autowired
    private TemplateService templateService;


    private VolumeEntity findAndUpdateVolumeStatus(long volumeId, int status) {
        VolumeEntity volume = this.volumeDao.findById(volumeId);
        if (volume == null) {
            throw new CodeException(ErrorCode.VOLUME_NOT_FOUND, "磁盘不存在");
        }
        if (!Objects.equals(volume.getStatus(), Constant.VolumeStatus.READY)) {
            throw new CodeException(ErrorCode.VOLUME_NOT_READY, "磁盘当前状态未就绪");
        }
        volume.setStatus(status);
        this.volumeDao.update(volume);
        return volume;
    }


    public List<VolumeEntity> listGuestVolumes(long guestId) {
        List<VolumeEntity> diskList = this.volumeDao.listByGuestId(guestId);
        diskList.sort((o1, o2) -> {
            if (Objects.equals(o1.getStatus(), o2.getStatus())) {
                return Long.compare(o1.getVolumeId(), o2.getVolumeId());
            }
            if (o1.getStatus() == Constant.VolumeStatus.READY) {
                return -1;
            }
            if (o2.getStatus() == Constant.VolumeStatus.READY) {
                return 1;
            }
            return Integer.compare(o1.getStatus(), o2.getStatus());
        });

        return diskList;
    }

    public Page<VolumeEntity> search(Long storageId, Integer status, Long templateId, String volumeType, String keyword, long no, long size) {
        return this.volumeDao.search(storageId, status, templateId, volumeType, keyword, no, size);

    }

    public List<VolumeEntity> listVolumes() {
        return this.volumeDao.listAll();
    }

    public List<VolumeEntity> listNoAttachVolumes(long guestId) {
        GuestEntity guest = this.guestDao.findById(guestId);
        List<VolumeEntity> volumeList = this.volumeDao.listByGuestId(0);
        long allowHostId = guest == null ? 0 : guest.getBindHostId();
        List<VolumeEntity> models = new ArrayList<>();
        for (VolumeEntity volume : volumeList) {
            if (!Objects.equals(volume.getStatus(), Constant.VolumeStatus.READY)) {
                continue;
            }
            if (allowHostId == 0 || volume.getHostId() == 0 || volume.getHostId() == allowHostId) {
                models.add(volume);
            }
        }
        return models;
    }


    @Transactional(rollbackFor = Exception.class)
    public VolumeEntity createVolume(String description, long storageId, long templateId, long volumeSize) {
        if (StringUtils.isEmpty(description)) {
            throw new CodeException(ErrorCode.PARAM_ERROR, "请输入磁盘备注");
        }
        StorageEntity storage = this.allocateService.allocateStorage(Constant.StorageCategory.VOLUME, storageId);
        String volumeType = getVolumeType(storage);
        String volumeName = NameUtil.generateVolumeName();
        VolumeEntity volume = VolumeEntity.builder()
                .storageId(storage.getStorageId())
                .templateId(0L)
                .hostId(storage.getHostId())
                .description(description)
                .name(volumeName)
                .path(storage.getMountPath() + "/" + volumeName)
                .type(volumeType)
                .capacity(volumeSize)
                .allocation(0L)
                .status(Constant.VolumeStatus.CREATING)
                .deviceDriver("")
                .guestId(0L)
                .deviceId(0)
                .createTime(new Date())
                .device(Constant.DeviceType.DISK)
                .serial(DiskSerialUtil.generateDiskSerial())
                .build();
        volume = this.volumeDao.insert(volume);
        BaseOperateParam operateParam = CreateVolumeOperate.builder().id(UUID.randomUUID().toString()).title("创建磁盘[" + volume.getName() + "]").volumeId(volume.getVolumeId()).templateId(templateId).build();
        operateTask.addTask(operateParam);

        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(volume.getVolumeId()).type(Constant.NotifyType.UPDATE_VOLUME).build());
        return volume;
    }

    @Transactional(rollbackFor = Exception.class)
    public CloneInfo cloneVolume(String description, long sourceVolumeId, long storageId) {

        StorageEntity storage = this.allocateService.allocateStorage(Constant.StorageCategory.VOLUME, storageId);
        String volumeType = getVolumeType(storage);
        String volumeName = NameUtil.generateVolumeName();
        VolumeEntity volume = this.findAndUpdateVolumeStatus(sourceVolumeId, Constant.VolumeStatus.CLONE);
        if (volume.getHostId() > 0 && storage.getHostId() > 0 && !Objects.equals(volume.getHostId(), storage.getHostId())) {
            throw new CodeException(ErrorCode.SERVER_ERROR, "跨宿主机本地磁盘无法完成克隆，如需进行操作，请先迁移到共享存储，然后再进行克隆");
        }
        if (volume.getGuestId() > 0) {
            GuestEntity guest = this.getVolumeGuest(sourceVolumeId);
            if (guest != null) {
                switch (guest.getStatus()) {
                    case Constant.GuestStatus.STOP:
                    case Constant.GuestStatus.ERROR:
                        break;
                    default:
                        throw new CodeException(ErrorCode.GUEST_NOT_STOP, "当前磁盘所在虚拟机正在运行,请关机后重试");
                }
            }
        }
        volume.setStatus(Constant.VolumeStatus.CLONE);
        this.volumeDao.update(volume);
        VolumeEntity cloneVolume = VolumeEntity.builder()
                .storageId(storage.getStorageId())
                .hostId(storage.getHostId())
                .templateId(volume.getTemplateId())
                .name(volumeName)
                .description(description)
                .path(storage.getMountPath() + "/" + volumeName)
                .type(volumeType)
                .capacity(volume.getCapacity())
                .allocation(0L)
                .deviceId(0)
                .deviceDriver("")
                .guestId(0L)
                .status(Constant.VolumeStatus.CREATING)
                .device(Constant.DeviceType.DISK)
                .serial(DiskSerialUtil.generateDiskSerial())
                .createTime(new Date())
                .build();
        cloneVolume = this.volumeDao.insert(cloneVolume);
        BaseOperateParam operateParam = CloneVolumeOperate.builder().id(UUID.randomUUID().toString())
                .sourceVolumeId(volume.getVolumeId())
                .targetVolumeId(cloneVolume.getVolumeId())
                .title("克隆磁盘[" + volume.getName() + "]")
                .build();
        operateTask.addTask(operateParam);
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(volume.getVolumeId()).type(Constant.NotifyType.UPDATE_VOLUME).build());
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(cloneVolume.getVolumeId()).type(Constant.NotifyType.UPDATE_VOLUME).build());
        return CloneInfo.builder().source(volume).clone(cloneVolume).build();
    }

    @Transactional(rollbackFor = Exception.class)
    public VolumeEntity resizeVolume(long volumeId, long size) {
        if (size <= 0) {
            throw new CodeException(ErrorCode.PARAM_ERROR, "请输入新增的磁盘大小");
        }
        VolumeEntity volume = this.findAndUpdateVolumeStatus(volumeId, Constant.VolumeStatus.RESIZE);
        volume.setCapacity(volume.getCapacity() + size);
        volume.setStatus(Constant.VolumeStatus.RESIZE);
        this.volumeDao.update(volume);
        BaseOperateParam operateParam = ResizeVolumeOperate.builder().id(UUID.randomUUID().toString())
                .title("更改磁盘大小[" + volume.getName() + "]")
                .volumeId(volume.getVolumeId())
                .size(volume.getCapacity())
                .build();
        operateTask.addTask(operateParam);
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(volume.getVolumeId()).type(Constant.NotifyType.UPDATE_VOLUME).build());
        return volume;
    }

    @Transactional(rollbackFor = Exception.class)
    public MigrateVolumeInfo migrateVolume(long sourceVolumeId, long storageId) {
        StorageEntity storage = this.allocateService.allocateStorage(Constant.StorageCategory.VOLUME, storageId);
        String volumeType = getVolumeType(storage);
        String volumeName = NameUtil.generateVolumeName();
        VolumeEntity volume = this.findAndUpdateVolumeStatus(sourceVolumeId, Constant.VolumeStatus.MIGRATE);
        if (volume.getHostId() > 0 && storage.getHostId() > 0 && !Objects.equals(volume.getHostId(), storage.getHostId())) {
            throw new CodeException(ErrorCode.SERVER_ERROR, "跨宿主机本地磁盘无法完成迁移，如需进行操作，请先迁移到共享存储，然后再进行迁移");
        }
        if (volume.getGuestId() > 0) {
            GuestEntity guest = this.getVolumeGuest(sourceVolumeId);
            if (guest != null) {
                switch (guest.getStatus()) {
                    case Constant.GuestStatus.STOP:
                    case Constant.GuestStatus.ERROR:
                        break;
                    default:
                        throw new CodeException(ErrorCode.GUEST_NOT_STOP, "当前磁盘所在虚拟机正在运行,请关机后重试");
                }
            }
        }
        volume.setStatus(Constant.VolumeStatus.MIGRATE);
        this.volumeDao.update(volume);
        VolumeEntity migrateVolume = VolumeEntity.builder()
                .description(volume.getDescription())
                .storageId(storage.getStorageId())
                .hostId(storage.getHostId())
                .templateId(volume.getTemplateId())
                .name(volumeName)
                .path(storage.getMountPath() + "/" + volumeName)
                .type(volumeType)
                .capacity(volume.getCapacity())
                .allocation(0L)
                .status(Constant.VolumeStatus.CREATING)
                .deviceId(0)
                .deviceDriver("")
                .guestId(0L)
                .createTime(new Date())
                .device(Constant.DeviceType.DISK)
                .serial(DiskSerialUtil.generateDiskSerial())
                .build();
        migrateVolume = this.volumeDao.insert(migrateVolume);
        BaseOperateParam operateParam = MigrateVolumeOperate.builder().id(UUID.randomUUID().toString())
                .title("迁移磁盘[" + volume.getName() + "]")
                .sourceVolumeId(volume.getVolumeId())
                .targetVolumeId(migrateVolume.getVolumeId())
                .build();
        operateTask.addTask(operateParam);
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(volume.getVolumeId()).type(Constant.NotifyType.UPDATE_VOLUME).build());
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(migrateVolume.getVolumeId()).type(Constant.NotifyType.UPDATE_VOLUME).build());
        return MigrateVolumeInfo.builder().source(volume).migrate(migrateVolume).build();
    }

    @Transactional(rollbackFor = Exception.class)
    public List<VolumeEntity> batchDestroyVolume(List<Long> volumeIds) {
        List<VolumeEntity> models = new ArrayList<>(volumeIds.size());
        for (Long volumeId : volumeIds) {
            try {
                models.add(this.destroyVolume(volumeId));
            } catch (Exception ignored) {

            }
        }
        return models;
    }

    @Transactional(rollbackFor = Exception.class)
    public VolumeEntity createVolumeTemplate(long volumeId, String name, String arch) {
        this.templateService.createVolumeTemplate(volumeId, name, arch);
        return this.getVolumeById(volumeId);
    }

    @Transactional(rollbackFor = Exception.class)
    public VolumeEntity destroyVolume(long volumeId) {
        VolumeEntity volume = this.volumeDao.findById(volumeId);
        if (volume == null) {
            throw new CodeException(ErrorCode.VOLUME_NOT_FOUND, "磁盘不存在");
        }
        switch (volume.getStatus()) {
            case Constant.VolumeStatus.ERROR:
            case Constant.VolumeStatus.READY: {
                if (volume.getGuestId() > 0) {
                    throw new CodeException(ErrorCode.GUEST_VOLUME_HAS_ATTACH_ERROR, "当前磁盘被系统挂载");
                }
                volume.setStatus(Constant.VolumeStatus.DESTROY);
                volumeDao.update(volume);
                DestroyVolumeOperate operate = DestroyVolumeOperate.builder().id(UUID.randomUUID().toString()).title("销毁磁盘[" + volume.getName() + "]").volumeId(volumeId).build();
                int timeout = volume.getStatus() == Constant.VolumeStatus.ERROR ? 0 : configService.getConfig(ConfigKey.DEFAULT_DESTROY_DELAY_MINUTE);
                operateTask.addTask(operate, timeout, false);

                NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(volume.getVolumeId()).type(Constant.NotifyType.UPDATE_VOLUME).build());
                return volume;
            }
            case Constant.VolumeStatus.DESTROY: {
                DestroyVolumeOperate operate = DestroyVolumeOperate.builder().id(UUID.randomUUID().toString()).title("销毁磁盘[" + volume.getName() + "]").volumeId(volumeId).build();
                operateTask.addTask(operate, 0, true);
                NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(volume.getVolumeId()).type(Constant.NotifyType.UPDATE_VOLUME).build());
                return volume;
            }
            default:
                throw new CodeException(ErrorCode.VOLUME_NOT_READY, "磁盘当前状态未就绪");
        }
    }

}

