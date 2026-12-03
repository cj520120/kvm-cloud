package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author chenjun
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SimpleVolumeModel {

    private Long volumeId;
    private String description;
    private long templateId;
    private long storageId;
    private long hostId;
    private String name;
    private String path;
    private long capacity;
    private long allocation;
    private String device;
    private String type;
    private int status;

    private long guestId;
    private int deviceId;
    private String deviceDriver;
    private String serial;
    private Date createTime;
    private SimpleGuestModel guest;

}
