package cn.ruiyun.cloud.management.data.dao;

import cn.ruiyun.cloud.management.data.entity.ComponentGuestEntity;
import cn.ruiyun.cloud.management.data.mapper.ComponentGuestMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ComponentGuestDao {
    @Autowired
    private ComponentGuestMapper mapper;

    public ComponentGuestEntity findById(long id) {
        return mapper.selectById(id);
    }

    public List<ComponentGuestEntity> listAll() {
        return mapper.selectList(new QueryWrapper<>());
    }

    public void deleteById(long id) {
        mapper.deleteById(id);
    }

    public void update(ComponentGuestEntity entity) {
        mapper.updateById(entity);
    }

    public ComponentGuestEntity insert(ComponentGuestEntity entity) {
        mapper.insert(entity);
        return entity;
    }

    public void deleteByComponentId(long componentId) {
        mapper.delete(new QueryWrapper<ComponentGuestEntity>().eq(ComponentGuestEntity.COMPONENT_ID, componentId));
    }

    public List<ComponentGuestEntity> listByComponentId(Long componentId) {
        return mapper.selectList(new QueryWrapper<ComponentGuestEntity>().eq(ComponentGuestEntity.COMPONENT_ID, componentId));
    }

    public ComponentGuestEntity findByGuestId(Long guestId) {
        return mapper.selectOne(new QueryWrapper<ComponentGuestEntity>().eq(ComponentGuestEntity.GUEST_ID, guestId));
    }

    public List<ComponentGuestEntity> listByComponentIdAndHostId(long componentId, long hostId) {
        return mapper.selectList(new QueryWrapper<ComponentGuestEntity>()
                .eq(ComponentGuestEntity.COMPONENT_ID, componentId)
                .eq(ComponentGuestEntity.HOST_ID, hostId));
    }

    public void deleteByGuestId(Long guestId) {
        mapper.delete(new QueryWrapper<ComponentGuestEntity>().eq(ComponentGuestEntity.GUEST_ID, guestId));
    }
}
