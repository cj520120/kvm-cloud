package cn.ruiyun.cloud.management.data.dao;

import cn.ruiyun.cloud.common.bean.Page;
import cn.ruiyun.cloud.management.data.entity.NatEntity;
import cn.ruiyun.cloud.management.data.mapper.NatMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Repository
public class NatDao {
    @Autowired
    private NatMapper mapper;

    public NatEntity findById(long id) {
        return mapper.selectById(id);
    }

    public List<NatEntity> listAll() {
        return mapper.selectList(new QueryWrapper<>());
    }

    public Page<NatEntity> search(String keyword, long componentId, long no, long size) {
        QueryWrapper<NatEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq(NatEntity.COMPONENT_ID, componentId);
        if (!ObjectUtils.isEmpty(keyword)) {
            queryWrapper.and(o -> {
                String condition = "%" + keyword + "%";
                QueryWrapper<NatEntity> wrapper = o;
                wrapper.like(NatEntity.LOCAL_PORT, condition)
                        .or().like(NatEntity.PROTOCOL, condition)
                        .or().like(NatEntity.REMOTE_IP, condition)
                        .or().like(NatEntity.REMOTE_PORT, condition);
            });
        }
        long nCount = Math.toIntExact(this.mapper.selectCount(queryWrapper));
        long nOffset = (no - 1) * size;
        queryWrapper.last("limit " + nOffset + ", " + size);
        List<NatEntity> list = this.mapper.selectList(queryWrapper);
        Page<NatEntity> page = Page.create(nCount, nOffset, size);
        page.setList(list);
        return page;

    }

    public void deleteById(long id) {
        mapper.deleteById(id);
    }

    public void update(NatEntity entity) {
        mapper.updateById(entity);
    }

    public NatEntity insert(NatEntity entity) {
        mapper.insert(entity);
        return entity;
    }

    public void deleteByComponentId(Long componentId) {
        mapper.delete(new QueryWrapper<NatEntity>().eq(NatEntity.COMPONENT_ID, componentId));
    }

    public List<NatEntity> listByComponentId(long componentId) {
        return mapper.selectList(new QueryWrapper<NatEntity>().eq(NatEntity.COMPONENT_ID, componentId));
    }
}
