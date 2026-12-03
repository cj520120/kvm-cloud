package cn.ruiyun.cloud.management.servcie;

import cn.ruiyun.cloud.common.bean.Page;
import cn.ruiyun.cloud.common.error.CodeException;
import cn.ruiyun.cloud.common.util.Constant;
import cn.ruiyun.cloud.common.util.ErrorCode;
import cn.ruiyun.cloud.management.data.entity.GroupEntity;
import cn.ruiyun.cloud.management.util.NotifyContextHolderUtil;
import cn.ruiyun.cloud.management.websocket.message.NotifyData;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * @author chenjun
 */
@Service
public class GroupService extends AbstractService {


    @Transactional(rollbackFor = Exception.class)
    public GroupEntity createGroup(String groupName) {
        GroupEntity entity = GroupEntity.builder().groupName(groupName).createTime(new Date()).build();
        groupDao.insert(entity);
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(entity.getGroupId()).type(Constant.NotifyType.UPDATE_GROUP).build());
        return entity;
    }

    public Page<GroupEntity> search(String keyword, long no, long size) {
        Page<GroupEntity> page = this.groupDao.search(keyword, no, size);
        return page;
    }

    public GroupEntity getGroupById(Long groupId) {
        GroupEntity entity = groupDao.findById(groupId);
        if (entity == null) {
            throw new CodeException(ErrorCode.GROUP_NOT_FOUND, "群组不存在");
        }
        return entity;
    }

    @Transactional(rollbackFor = Exception.class)
    public GroupEntity updateGroup(long groupId, String groupName) {
        GroupEntity entity = groupDao.findById(groupId);
        if (entity == null) {
            throw new CodeException(ErrorCode.GROUP_NOT_FOUND, "群组不存在");
        }
        entity.setGroupName(groupName);
        groupDao.update(entity);
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(entity.getGroupId()).type(Constant.NotifyType.UPDATE_GROUP).build());
        return entity;
    }

    @Transactional(rollbackFor = Exception.class)

    public void deleteGroup(long groupId) {
        groupDao.deleteById(groupId);
        NotifyContextHolderUtil.append(NotifyData.<Void>builder().id(groupId).type(Constant.NotifyType.UPDATE_GROUP).build());

    }

    public List<GroupEntity> listGroups() {
        List<GroupEntity> entities = groupDao.listAll();
        return entities;
    }


    public List<GroupEntity> listGroupByIds(List<Long> groupIds) {
        return this.groupDao.listByIds(groupIds);
    }
}
