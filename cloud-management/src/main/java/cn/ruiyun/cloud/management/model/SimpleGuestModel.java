package cn.ruiyun.cloud.management.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Date;

/**
 * @author chenjun
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class SimpleGuestModel {
    private long guestId;
    private String uuid;
    private String name;
    private String description;
    private int cpu;
    private long memory;
    private String arch;
    private int share;
    private long cdRoom;
    private long hostId;
    private long schemeId;
    private long bindHostId;
    private long lastHostId;
    private int type;
    private long networkId;
    private long groupId;
    private int status;
    private int systemCategory;
    private int bootstrapType;
    private String guestIp;
    private Date lastStartTime;
    private Date createTime;
}
