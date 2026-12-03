package cn.ruiyun.cloud.management.data.dao;

import cn.ruiyun.cloud.management.data.entity.TemplateVolumeEntity;
import cn.ruiyun.cloud.management.data.mapper.TemplateVolumeMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public class TemplateVolumeDao {
    @Autowired
    private TemplateVolumeMapper mapper;

    public TemplateVolumeEntity findById(long id) {
        return mapper.selectById(id);
    }

    public List<TemplateVolumeEntity> listAll() {
        return mapper.selectList(new QueryWrapper<>());
    }

    public void deleteById(long id) {
        mapper.deleteById(id);
    }

    public void update(TemplateVolumeEntity entity) {
        mapper.updateById(entity);
    }

    public TemplateVolumeEntity insert(TemplateVolumeEntity entity) {
        mapper.insert(entity);
        return entity;
    }

    public List<TemplateVolumeEntity> listByStorageId(long storageId) {
        return mapper.selectList(new QueryWrapper<TemplateVolumeEntity>().eq(TemplateVolumeEntity.STORAGE_ID, storageId));
    }

    public void deleteByTemplateId(Long templateId) {
        mapper.delete(new QueryWrapper<TemplateVolumeEntity>().eq(TemplateVolumeEntity.TEMPLATE_ID, templateId));
    }

    public List<TemplateVolumeEntity> listByTemplateId(Long templateId) {
        return mapper.selectList(new QueryWrapper<TemplateVolumeEntity>().eq(TemplateVolumeEntity.TEMPLATE_ID, templateId));
    }

    public void deleteByStorageId(long storageId) {
        mapper.delete(new QueryWrapper<TemplateVolumeEntity>().eq(TemplateVolumeEntity.STORAGE_ID, storageId));
    }

    public void deleteBatchIds(Collection<Long> collect) {
        mapper.deleteBatchIds(collect);
    }
}
